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
import org.entities.Mesaj;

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

    public List<JobDto> findAllJobs() {
        List<JobPractica> entities = em.createQuery("SELECT j FROM JobPractica j", JobPractica.class)
                .getResultList();
        return entities.stream().map(this::mapToDto).collect(Collectors.toList());
    }

    public List<JobDto> findApprovedJobs() {
        List<JobPractica> entities = em.createQuery("SELECT j FROM JobPractica j WHERE j.status = 'ACCEPTED'", JobPractica.class)
                .getResultList();
        return entities.stream().map(this::mapToDto).collect(Collectors.toList());
    }

    public void createJob(String domeniu, String firma, String perioada, String nume, String desc, Integer locuri, String emailCreator) {

        if (emailCreator == null || emailCreator.isEmpty()) {
            throw new SecurityException("Utilizator neidentificat.");
        }

        boolean isCompanie = emailCreator.contains("@companie");
        boolean isDepartament = emailCreator.contains("@ulbsibiu");

        if (!isCompanie && !isDepartament) {
            throw new SecurityException("Acces interzis: Doar Companiile si Departamentul pot crea joburi.");
        }

        JobPractica entity = new JobPractica();
        entity.setDomeniu(domeniu);
        entity.setFirma(firma);
        entity.setPerioada(perioada);
        entity.setNumePozitie(nume);
        entity.setDescriere(desc);
        entity.setNumarPosturi(locuri);
        entity.setStatus("PENDING");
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
                            "SELECT COUNT(c) FROM Candidatura c WHERE c.jobId = :jId AND c.status = 'ACCEPTED'", Long.class)
                    .setParameter("jId", c.getJobId())
                    .getSingleResult();

            if (acceptedCount >= job.getNumarPosturi()) {
                return "LIMIT_REACHED";
            }
        }

        c.setStatus(newStatus);
        return "SUCCESS";
    }

    public void createApplication(Long jobId, String nume, String email, String cvName, String mesaj) {
        Candidatura application = new Candidatura();
        application.setJobId(jobId);
        application.setNumeStudent(nume);
        application.setEmailStudent(email);
        application.setCvFileName(cvName);
        application.setMesaj(mesaj);
        application.setStatus("PENDING");
        em.persist(application);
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
}