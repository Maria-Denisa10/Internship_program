package org.ejb;

import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.NoResultException;

import org.common.UserDto;
import org.entities.JobPractica;
import org.entities.RepartizareDepartament;
import org.entities.User;
import org.entities.UserGroup;
import org.servlets.PasswordBean;



import java.util.List;

@Stateless
public class UserBean {

    @Inject
    private PasswordBean passwordBean;

    @PersistenceContext
    private EntityManager entityManager;

    public UserDto findByEmail(String email) {
        try {
            User user = entityManager.createQuery(
                            "SELECT u FROM User u WHERE u.email = :email", User.class)
                    .setParameter("email", email)
                    .getSingleResult();

            return new UserDto(user.getId(), user.getUsername(), user.getEmail(),
                    user.getDescription(), user.getCvFileName(),
                    user.getMedieAn1(), user.getMedieAn2(),
                    user.getMedieAn3(), user.getMedieAn4());
        } catch (NoResultException e) {
            return null;
        }
    }

    public List<UserDto> getUnassignedStudents() {
        return entityManager.createQuery(
                        "SELECT u FROM User u WHERE u.email NOT IN " +
                                "(SELECT c.emailStudent FROM Candidatura c WHERE c.status = 'ACCEPTED')", User.class)
                .getResultList()
                .stream()
                .map(u -> new UserDto(u.getId(), u.getUsername(), u.getEmail(), u.getDescription(),
                        u.getCvFileName(), u.getMedieAn1(), u.getMedieAn2(),
                        u.getMedieAn3(), u.getMedieAn4()))
                .collect(java.util.stream.Collectors.toList());
    }

    public List<UserDto> findAllUsers() {
        return entityManager.createQuery("SELECT u FROM User u", User.class)
                .getResultList()
                .stream()
                .map(u -> new UserDto(
                        u.getId(),
                        u.getUsername(),
                        u.getEmail(),
                        u.getDescription(),
                        u.getCvFileName(),
                        u.getMedieAn1(),
                        u.getMedieAn2(),
                        u.getMedieAn3(),
                        u.getMedieAn4()
                ))
                .collect(java.util.stream.Collectors.toList());
    }

    public void updateProfile(String email, String description, String cvFileName,
                              String m1, String m2, String m3, String m4) {
        try {
            User user = entityManager.createQuery("SELECT u FROM User u WHERE u.email = :email", User.class)
                    .setParameter("email", email)
                    .getSingleResult();

            if (user != null) {
                user.setDescription(description);
                if (cvFileName != null) user.setCvFileName(cvFileName);
                user.setMedieAn1(m1);
                user.setMedieAn2(m2);
                user.setMedieAn3(m3);
                user.setMedieAn4(m4);
                entityManager.flush();
            }
        } catch (NoResultException e) {
            // ignorăm
        }
    }

    public void importStudent(String nume, String email, String parola,
                              String m1, String m2, String m3, String m4) {
        try {
            String cleanEmail = (email != null) ? email.trim() : "";
            String cleanName  = (nume != null) ? nume.trim() : "";
            String cleanPass  = (parola != null) ? parola.trim() : "";

            if (cleanEmail.isEmpty() || cleanName.isEmpty() || cleanPass.isEmpty()) return;

            //  verificăm dacă userul există deja
            Long countEmail = (Long) entityManager.createQuery(
                            "SELECT COUNT(u) FROM User u WHERE LOWER(u.email) = LOWER(:email)")
                    .setParameter("email", cleanEmail)
                    .getSingleResult();
            if (countEmail != null && countEmail > 0) return;

            // username
            String username = cleanEmail.contains("@")
                    ? cleanEmail.substring(0, cleanEmail.indexOf("@"))
                    : cleanName;
            username = username.replaceAll("[^a-zA-Z0-9._-]", "_");

            Long countUsername = (Long) entityManager.createQuery(
                            "SELECT COUNT(u) FROM User u WHERE LOWER(u.username) = LOWER(:username)")
                    .setParameter("username", username)
                    .getSingleResult();
            if (countUsername != null && countUsername > 0) {
                username = username + "_" + System.currentTimeMillis();
            }

            //  hash parolă
            String hashed = passwordBean.convertToSha256(cleanPass);
            if (hashed == null) return;

            //insert USERS
            User u = new User();
            u.setEmail(cleanEmail);
            u.setUsername(username);
            u.setPassword(hashed);
            u.setCvFileName("");
            u.setDescription("");
            u.setMedieAn1(m1 != null ? m1.trim() : "");
            u.setMedieAn2(m2 != null ? m2.trim() : "");
            u.setMedieAn3(m3 != null ? m3.trim() : "");
            u.setMedieAn4(m4 != null ? m4.trim() : "");

            entityManager.persist(u);

            // verificare USER_GROUPS
            Long roleCount = (Long) entityManager.createQuery(
                            "SELECT COUNT(g) FROM UserGroup g " +
                                    "WHERE LOWER(g.email) = LOWER(:email) AND g.groupname = :role")
                    .setParameter("email", cleanEmail)
                    .setParameter("role", "STUDENT")
                    .getSingleResult();

            // insert USER_GROUPS (STUDENT, status NULL)
            if (roleCount == null || roleCount == 0) {
                UserGroup g = new UserGroup(cleanEmail, "STUDENT", null);
                entityManager.persist(g);
            }

            entityManager.flush();

        } catch (Exception e) {
            System.err.println("Eroare import in users: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void updateUserGroupStatus(String email, String status) {
        entityManager.createNativeQuery(
                        "UPDATE user_groups SET status = ? WHERE LOWER(TRIM(email)) = LOWER(TRIM(?)) AND groupname = ?"
                )
                .setParameter(1, status)
                .setParameter(2, email)
                .setParameter(3, "STUDENT")
                .executeUpdate();
    }


    public void assignToFaculty(String email, String nume) {
        try {
            if (email == null || email.trim().isEmpty()) return;

            // 1) găsim jobul departamentului (cel mai nou)
            Object[] job = (Object[]) entityManager.createQuery(
                            "SELECT j.id, j.domeniu FROM JobPractica j WHERE j.firma = :firma ORDER BY j.id DESC"
                    )
                    .setParameter("firma", "DEPARTAMENT")
                    .setMaxResults(1)
                    .getSingleResult();

            Long jobId = (Long) job[0];
            String domeniu = (String) job[1];

            // 2) inserăm în candidaturi ca să apară oficial ca alocat (PENDING sau REPARTIZAT_FACULTATE - cum vrei)
            entityManager.createNativeQuery(
                            "INSERT INTO candidaturi (jobId, numeStudent, emailStudent, status, mesaj) VALUES (?, ?, ?, ?, ?)")
                    .setParameter(1, jobId)
                    .setParameter(2, nume)
                    .setParameter(3, email)
                    .setParameter(4, "REPARTIZAT_FACULTATE")
                    .setParameter(5, "Repartizat automat la jobul departamentului.")
                    .executeUpdate();

            // 3) actualizăm user_groups.status (dacă ai introdus coloana status acolo)
            entityManager.createNativeQuery(
                            "UPDATE user_groups SET status=? WHERE LOWER(TRIM(email))=LOWER(TRIM(?)) AND groupname=?")
                    .setParameter(1, "REPARTIZAT_FACULTATE")
                    .setParameter(2, email)
                    .setParameter(3, "STUDENT")
                    .executeUpdate();

            // 4) inserăm în tabela nouă repartizari_departament
            RepartizareDepartament r = new RepartizareDepartament();
            r.setEmail(email.trim());
            r.setNumeStudent(nume != null ? nume.trim() : "");
            r.setJobId(jobId);
            r.setDomeniu(domeniu != null ? domeniu : "");
            r.setCreatedAt(new java.sql.Timestamp(System.currentTimeMillis()));

            entityManager.persist(r);
            entityManager.flush();

        } catch (NoResultException ex) {
            // nu există niciun job cu firma=DEPARTAMENT
            System.err.println("Nu exista job in job_practica cu firma='DEPARTAMENT'.");
        } catch (Exception e) {
            System.err.println("Eroare la repartizare: " + e.getMessage());
            throw e; // ca să vezi eroarea reală în log dacă e cazul
        }
    }

    public void assignStudentToDepartamentJob(String email, Long jobId) {

        if (email == null || email.trim().isEmpty() || jobId == null) return;

        String cleanEmail = email.trim();

        try {
            // 1) ia studentul din users (cu TRIM pe ambele părți)
            User u;
            try {
                u = entityManager.createQuery(
                                "SELECT x FROM User x WHERE LOWER(TRIM(x.email)) = LOWER(TRIM(:email))",
                                User.class)
                        .setParameter("email", cleanEmail)
                        .getSingleResult();
            } catch (jakarta.persistence.NoResultException ex) {
                System.err.println("[assignStudentToDepartamentJob] Nu exista user in USERS pentru email: " + cleanEmail);
                return;
            }

            // 2) ia jobul
            JobPractica job = entityManager.find(JobPractica.class, jobId);
            if (job == null) {
                System.err.println("[assignStudentToDepartamentJob] Job inexistent, jobId=" + jobId);
                return;
            }

            // 3) evită dubluri
            Number cnt = (Number) entityManager.createNativeQuery(
                            "SELECT COUNT(*) FROM repartizari_departament " +
                                    "WHERE LOWER(TRIM(email))=LOWER(TRIM(?)) AND jobId=?")
                    .setParameter(1, cleanEmail)
                    .setParameter(2, jobId)
                    .getSingleResult();

            if (cnt != null && cnt.longValue() > 0) {
                System.err.println("[assignStudentToDepartamentJob] Deja exista repartizare pentru " + cleanEmail + " jobId=" + jobId);
                return;
            }

            // 4) persist repartizare (varianta A)
            RepartizareDepartament r = new RepartizareDepartament();
            r.setEmail(u.getEmail());
            r.setNumeStudent(u.getUsername());
            r.setJobId(job.getId());
            r.setDomeniu(job.getDomeniu());
            r.setCreatedAt(new java.sql.Timestamp(System.currentTimeMillis()));
            entityManager.persist(r);

            // 5) update user_groups.status
            int upd = entityManager.createNativeQuery(
                            "UPDATE user_groups SET status=? " +
                                    "WHERE LOWER(TRIM(email))=LOWER(TRIM(?)) AND groupname='STUDENT'")
                    .setParameter(1, "REP_DEP")
                    .setParameter(2, cleanEmail)
                    .executeUpdate();

            System.err.println("[assignStudentToDepartamentJob] update user_groups rows=" + upd + " email=" + cleanEmail);

            entityManager.flush();

        } catch (Exception e) {
            System.err.println("[assignStudentToDepartamentJob] EROARE pentru email=" + cleanEmail + " jobId=" + jobId);
            e.printStackTrace();   // asta îți va arăta cauza REALĂ în log
            throw e;               // lasă GlassFish să o raporteze complet
        }
    }






    public List<UserDto> getUnassignedStudentsFromGroups() {

        String sql =
                "SELECT u.username, u.email, ug.status " +
                        "FROM users u " +
                        "JOIN user_groups ug ON LOWER(TRIM(u.email)) = LOWER(TRIM(ug.email)) " +
                        "WHERE ug.groupname = 'STUDENT' " +
                        "AND (ug.status IS NULL OR ug.status IN ('PENDING','REJECTED'))";

        try {
            List<Object[]> results = entityManager.createNativeQuery(sql).getResultList();
            List<UserDto> dtos = new java.util.ArrayList<>();

            for (Object[] row : results) {
                String username = row[0] != null ? row[0].toString() : "";
                String email = row[1] != null ? row[1].toString() : "";
                String status = row[2] != null ? row[2].toString() : "";

                // folosim campul description din DTO ca să ducem status către JSP (cum făceai înainte)
                dtos.add(new UserDto(null, username, email, status, null, null, null, null, null));
            }
            return dtos;
        } catch (Exception e) {
            e.printStackTrace();
            return new java.util.ArrayList<>();
        }
    }


    public void updateDepartmentProfile(String email, String description, String profileImage) {
        try {
            User user = entityManager.createQuery("SELECT u FROM User u WHERE u.email = :email", User.class)
                    .setParameter("email", email)
                    .getSingleResult();

            if (user != null) {
                user.setDescription(description);
                if (profileImage != null && !profileImage.isEmpty()) {
                    user.setCvFileName(profileImage);
                }
                entityManager.flush();
            }
        } catch (NoResultException e) {
            System.err.println("Utilizatorul nu a fost găsit: " + email);
        }
    }

    public void updateProfileDepartament(String email, String description, String cvFileName,
                                         String m1, String m2, String m3, String m4) {
        try {
            User user = entityManager.createQuery("SELECT u FROM User u WHERE u.email = :email", User.class)
                    .setParameter("email", email)
                    .getSingleResult();

            if (user != null) {
                user.setDescription(description);
                if (cvFileName != null && !cvFileName.isEmpty()) {
                    user.setCvFileName(cvFileName);
                }
                entityManager.merge(user);
                entityManager.flush();
            }
        } catch (NoResultException e) {
            System.out.println("Utilizator negasit pentru update: " + email);
        }
    }
}
