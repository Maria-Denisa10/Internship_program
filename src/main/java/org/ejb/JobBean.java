package org.ejb;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import org.common.ApplicantDto;
import org.common.JobApplicantsDto;
import org.common.JobDto;
import org.common.MesajDto;

import org.entities.JobPractica;
import org.entities.Candidatura;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Stateless
public class JobBean {
    @PersistenceContext
    private EntityManager em;

    public List<JobDto> findAvailableJobs() {
        List<JobPractica> entities = em.createQuery(
                        "SELECT j FROM JobPractica j WHERE j.status = 'ACCEPTED' " +
                                "AND j.numarPosturi > (SELECT COUNT(c) FROM Candidatura c WHERE c.jobId = j.id AND c.status = 'ACCEPTED')",
                        JobPractica.class)
                .getResultList();

        return entities.stream().map(this::mapToDto).collect(Collectors.toList());
    }

    public List<JobDto> findJobsForCompany(String emailCreator) {
        List<JobPractica> entities = em.createQuery(
                        "SELECT j FROM JobPractica j " +
                                "WHERE LOWER(j.creatorEmail) = LOWER(:email) " +
                                "ORDER BY j.id DESC",
                        JobPractica.class)
                .setParameter("email", emailCreator)
                .getResultList();

        return entities.stream().map(this::mapToDto).collect(Collectors.toList());
    }

    // găsește toți aplicanții grupați după job pentru joburile create de compania logată

    public List<JobApplicantsDto> findApplicantsGroupedByJobForCreator(String creatorEmail) {

        List<JobPractica> jobs = em.createQuery(
                        "SELECT j FROM JobPractica j " +
                                "WHERE LOWER(j.creatorEmail) = LOWER(:email) " +
                                "ORDER BY j.id DESC",
                        JobPractica.class)
                .setParameter("email", creatorEmail)
                .getResultList();

        return jobs.stream().map(job -> {

            List<Candidatura> apps = em.createQuery(
                            "SELECT c FROM Candidatura c WHERE c.jobId = :jobId ORDER BY c.id DESC",
                            Candidatura.class)
                    .setParameter("jobId", job.getId())
                    .getResultList();

            List<ApplicantDto> applicantDtos = apps.stream()
                    .map(c -> new ApplicantDto(
                            c.getId(),
                            c.getJobId(),
                            job.getNumePozitie(),
                            c.getNumeStudent(),
                            c.getEmailStudent(),
                            c.getMesaj(),
                            c.getCvFileName(),
                            c.getNota(),
                            c.getStatus()
                    ))
                    .collect(Collectors.toList());

            return new JobApplicantsDto(mapToDto(job), applicantDtos);

        }).collect(Collectors.toList());
    }

// verifică dacă o aplicație aparține unui job creat de compania logată
    public boolean isApplicationOwnedByCreator(Long applicationId, String creatorEmail) {
        Long cnt = em.createQuery(
                        "SELECT COUNT(c) FROM Candidatura c " +
                                "WHERE c.id = :appId " +
                                "AND c.jobId IN (" +
                                "   SELECT j.id FROM JobPractica j WHERE LOWER(j.creatorEmail) = LOWER(:email)" +
                                ")",
                        Long.class
                )
                .setParameter("appId", applicationId)
                .setParameter("email", creatorEmail)
                .getSingleResult();

        return cnt != null && cnt > 0;
    }

    public List<JobDto> findAllJobs() {
        List<JobPractica> entities = em.createQuery("SELECT j FROM JobPractica j", JobPractica.class)
                .getResultList();
        return entities.stream().map(this::mapToDto).collect(Collectors.toList());
    }

    public List<JobDto> findApprovedJobs() {
        List<JobPractica> entities = em.createQuery(
                        "SELECT j FROM JobPractica j WHERE j.status = 'ACCEPTED'",
                        JobPractica.class)
                .getResultList();
        return entities.stream().map(this::mapToDto).collect(Collectors.toList());
    }

    public void createJob(String domeniu,
                          String firma,
                          String perioada,
                          String nume,
                          String desc,
                          Integer locuri,
                          String emailCreator) {

        if (emailCreator == null || emailCreator.isEmpty()) {
            throw new SecurityException("Utilizator neidentificat.");
        }

        boolean isCompanie = emailCreator.contains("@companie");
        boolean isDepartament = emailCreator.contains("@ulbsibiu");

        if (!isCompanie && !isDepartament) {
            throw new SecurityException("Acces interzis: Doar Companiile si Departamentul pot crea joburi.");
        }

        JobPractica entity = new JobPractica();
        entity.setCreatorEmail(emailCreator);

        entity.setDomeniu(domeniu);

        // firma: dacă e departament, o forțăm "DEPARTAMENT"
        if (isDepartament) {
            entity.setFirma("DEPARTAMENT");
        } else {
            entity.setFirma(firma != null ? firma.trim() : null);
        }

        entity.setPerioada(perioada);
        entity.setNumePozitie(nume);
        entity.setDescriere(desc);
        entity.setNumarPosturi(locuri);

        entity.setCreatorEmail(emailCreator);

        // status: departament ACCEPTED, altfel PENDING
        if (isDepartament) {
            entity.setStatus("ACCEPTED");
        } else {
            entity.setStatus("PENDING");
        }

        em.persist(entity);
    }

    public JobDto findById(Long jobId) {
        JobPractica job = em.find(JobPractica.class, jobId);
        return (job != null) ? mapToDto(job) : null;
    }

    public void updateJobStatus(Long jobId, String newStatus) {
        JobPractica job = em.find(JobPractica.class, jobId);
        if (job != null) {
            job.setStatus(newStatus);
        }
    }

    public String updateApplicantStatus(Long applicationId, String newStatus) {
        Candidatura c = em.find(Candidatura.class, applicationId);
        if (c == null) return "Error: Application not found";

        if ("ACCEPTED".equals(newStatus)) {
            JobPractica job = em.find(JobPractica.class, c.getJobId());

            Long acceptedCount = em.createQuery(
                            "SELECT COUNT(c) FROM Candidatura c WHERE c.jobId = :jId AND c.status = 'ACCEPTED'",
                            Long.class)
                    .setParameter("jId", c.getJobId())
                    .getSingleResult();

            if (job != null && acceptedCount >= job.getNumarPosturi()) {
                return "LIMIT_REACHED";
            }
        }

        //  update candidatura
        c.setStatus(newStatus);
        em.merge(c);
        em.flush();

        //  update user_groups.status (pentru STUDENT)
        String emailStudent = c.getEmailStudent();
        if (emailStudent != null && !emailStudent.trim().isEmpty()) {

            int updated = em.createNativeQuery(
                            "UPDATE user_groups " +
                                    "SET status = ? " +
                                    "WHERE LOWER(TRIM(email)) = LOWER(TRIM(?)) " +
                                    "AND groupname = ?")
                    .setParameter(1, newStatus)
                    .setParameter(2, emailStudent)
                    .setParameter(3, "STUDENT")
                    .executeUpdate();

            if (updated == 0) {
                em.createNativeQuery(
                                "INSERT INTO user_groups (email, groupname, status) VALUES (?, ?, ?)")
                        .setParameter(1, emailStudent.trim())
                        .setParameter(2, "STUDENT")
                        .setParameter(3, newStatus)
                        .executeUpdate();
            }
        }

        return "SUCCESS";
    }

    public void createApplication(Long jobId, String nume, String email, String cvName, String mesaj) {

        updateUserGroupStatus(email, "PENDING");

        Candidatura application = new Candidatura();
        application.setJobId(jobId);
        application.setNumeStudent(nume);
        application.setEmailStudent(email);
        application.setCvFileName(cvName);
        application.setMesaj(mesaj);
        application.setStatus("PENDING");
        em.persist(application);
    }

    // helper method
    private void updateUserGroupStatus(String email, String status) {
        if (email == null || email.trim().isEmpty()) return;

        int updated = em.createNativeQuery(
                        "UPDATE user_groups SET status = ? " +
                                "WHERE LOWER(TRIM(email)) = LOWER(TRIM(?)) " +
                                "AND groupname = ?")
                .setParameter(1, status)
                .setParameter(2, email)
                .setParameter(3, "STUDENT")
                .executeUpdate();

        if (updated == 0) {
            em.createNativeQuery(
                            "INSERT INTO user_groups (email, groupname, status) VALUES (?, ?, ?)")
                    .setParameter(1, email.trim())
                    .setParameter(2, "STUDENT")
                    .setParameter(3, status)
                    .executeUpdate();
        }
    }

    public List<JobApplicantsDto> findApplicantsGroupedByJob() {
        List<JobPractica> jobs = em.createQuery("SELECT j FROM JobPractica j", JobPractica.class).getResultList();

        return jobs.stream().map(job -> {
            List<Candidatura> apps = em.createQuery(
                            "SELECT c FROM Candidatura c WHERE c.jobId = :jobId ORDER BY c.id DESC",
                            Candidatura.class)
                    .setParameter("jobId", job.getId())
                    .getResultList();

            List<ApplicantDto> applicantDtos = apps.stream()
                    .map(c -> new ApplicantDto(
                            c.getId(),
                            c.getJobId(),
                            job.getNumePozitie(),
                            c.getNumeStudent(),
                            c.getEmailStudent(),
                            c.getMesaj(),
                            c.getCvFileName(),
                            c.getNota(),
                            c.getStatus()
                    )).collect(Collectors.toList());

            return new JobApplicantsDto(mapToDto(job), applicantDtos);
        }).collect(Collectors.toList());
    }


    public List<JobPractica> getDepartamentJobs() {
        return em.createQuery(
                        "SELECT j FROM JobPractica j WHERE j.firma = :firma",
                        JobPractica.class)
                .setParameter("firma", "DEPARTAMENT")
                .getResultList();
    }

    public ApplicantDto findApplicantByApplicationId(Long applicationId) {
        Candidatura c = em.find(Candidatura.class, applicationId);
        if (c == null) return null;

        JobPractica job = em.find(JobPractica.class, c.getJobId());
        String jobName = (job != null) ? job.getNumePozitie() : ("Job #" + c.getJobId());

        return new ApplicantDto(
                c.getId(),
                c.getJobId(),
                jobName,
                c.getNumeStudent(),
                c.getEmailStudent(),
                c.getMesaj(),
                c.getCvFileName(),
                c.getNota(),
                c.getStatus()
        );
    }

    public void updateApplicantGrade(Long applicationId, Integer nota) {
        Candidatura c = em.find(Candidatura.class, applicationId);
        if (c != null) {
            c.setNota(nota);
            em.merge(c);
        }
    }

    public void trimiteMesaj(String expeditor, String destinatar, String titlu, String continut) {
        org.entities.Mesaj mesaj = new org.entities.Mesaj();
        mesaj.setExpeditorEmail(expeditor);
        mesaj.setDestinatarEmail(destinatar);
        mesaj.setTitlu(titlu);
        mesaj.setContinut(continut);
        mesaj.setDataTrimitere(LocalDateTime.now());
        em.persist(mesaj);
    }

    public List<MesajDto> getMesajePentruUtilizator(String emailDestinatar) {
        try {
            List<org.entities.Mesaj> mesajeEntitate = em.createQuery(
                            "SELECT m FROM Mesaj m WHERE m.destinatarEmail = :email ORDER BY m.dataTrimitere DESC",
                            org.entities.Mesaj.class)
                    .setParameter("email", emailDestinatar)
                    .getResultList();

            List<MesajDto> mesajeDto = new ArrayList<>();
            for (org.entities.Mesaj m : mesajeEntitate) {
                mesajeDto.add(new MesajDto(
                        m.getId(),
                        m.getExpeditorEmail(),
                        m.getDestinatarEmail(),
                        m.getTitlu(),
                        m.getContinut(),
                        m.getDataTrimitere()
                ));
            }
            return mesajeDto;
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    private JobDto mapToDto(JobPractica j) {
        return new JobDto(
                j.getId(), j.getDomeniu(), j.getFirma(), j.getPerioada(),
                j.getNumePozitie(), j.getDescriere(), j.getNumarPosturi(), j.getStatus()
        );

    }
    public boolean hasPendingApplication(Long jobId, String studentEmail) {

        Long count = em.createQuery(
                        "SELECT COUNT(c) FROM Candidatura c " +
                                "WHERE c.jobId = :jobId " +
                                "AND LOWER(c.emailStudent) = LOWER(:email) " +
                                "AND c.status = 'PENDING'",
                        Long.class
                )
                .setParameter("jobId", jobId)
                .setParameter("email", studentEmail)
                .getSingleResult();

        return count != null && count > 0;
    }
    public List<Object[]> getApplicationsStatusForStudent(String emailStudent) {

        return em.createQuery(
                        "SELECT j.numePozitie, j.firma, c.status " +
                                "FROM Candidatura c, JobPractica j " +
                                "WHERE c.jobId = j.id " +
                                "AND LOWER(c.emailStudent) = LOWER(:email) " +
                                "ORDER BY c.id DESC",
                        Object[].class
                )
                .setParameter("email", emailStudent)
                .getResultList();
    }
    public String getCompanyNameByApplicationId(Long applicationId) {
        try {
            Candidatura c = em.find(Candidatura.class, applicationId);
            if (c != null) {
                JobPractica j = em.find(JobPractica.class, c.getJobId());
                return (j != null) ? j.getFirma() : "";
            }
        } catch (Exception e) { e.printStackTrace(); }
        return "";
    }
}
