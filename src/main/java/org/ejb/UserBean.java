package org.ejb;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.NoResultException;
import org.common.UserDto;
import org.entities.User;

import java.util.List;

@Stateless
public class UserBean {

    @PersistenceContext
    EntityManager entityManager;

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
        }
    }
    public List<Object[]> getAllImportedStudents() {
        return entityManager.createNativeQuery("SELECT nume, email, parola FROM import_excel_studenti").getResultList();
    }
    public void importStudent(String nume, String email, String parola) {
        try {
            entityManager.createNativeQuery(
                            "INSERT INTO import_excel_studenti (nume, email, parola) VALUES (?, ?, ?)")
                    .setParameter(1, nume)
                    .setParameter(2, email)
                    .setParameter(3, parola)
                    .executeUpdate();

            System.out.println("Salvat în noul tabel: " + email);
        } catch (Exception e) {
            System.err.println("Eroare la inserare: " + e.getMessage());
        }

    }

}