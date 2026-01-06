package org.ejb;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.common.ApplicantDto;
import org.common.JobApplicantsDto;
import org.common.JobDto;
import org.entities.JobPractica;
import org.entities.Candidatura;

import java.util.List;
import java.util.stream.Collectors;

@Stateless
public class JobBean {

    @PersistenceContext
    private EntityManager em;

    // 1. Returnează TOATE joburile (pentru Admin / Pagina de aprobare)
    public List<JobDto> findAllJobs() {
        List<JobPractica> entities = em.createQuery("SELECT j FROM JobPractica j", JobPractica.class)
                .getResultList();
        return entities.stream().map(this::mapToDto).collect(Collectors.toList());
    }

    // 2. Returnează doar joburile ACCEPTATE (pentru Dashboard Student)
    public List<JobDto> findApprovedJobs() {
        List<JobPractica> entities = em.createQuery("SELECT j FROM JobPractica j WHERE j.status = 'ACCEPTED'", JobPractica.class)
                .getResultList();
        return entities.stream().map(this::mapToDto).collect(Collectors.toList());
    }

    public void createJob(String domeniu, String firma, String perioada, String nume, String desc, Integer locuri) {
        JobPractica entity = new JobPractica();
        entity.setDomeniu(domeniu);
        entity.setFirma(firma);
        entity.setPerioada(perioada);
        entity.setNumePozitie(nume);
        entity.setDescriere(desc);
        entity.setNumarPosturi(locuri);
        entity.setStatus("PENDING"); // Setăm status inițial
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

    public void createApplication(Long jobId, String nume, String email, String cvName, String mesaj) {
        Candidatura application = new Candidatura();
        application.setJobId(jobId);
        application.setNumeStudent(nume);
        application.setEmailStudent(email);
        application.setCvFileName(cvName);
        application.setMesaj(mesaj);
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
                            c.getId(), c.getJobId(), job.getNumePozitie(),
                            c.getNumeStudent(), c.getEmailStudent(), c.getMesaj(),
                            c.getCvFileName(), null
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
                c.getId(), c.getJobId(), jobName,
                c.getNumeStudent(), c.getEmailStudent(), c.getMesaj(),
                c.getCvFileName(), null
        );
    }

    // Helper privat pentru mapare unitară
    private JobDto mapToDto(JobPractica j) {
        return new JobDto(
                j.getId(), j.getDomeniu(), j.getFirma(), j.getPerioada(),
                j.getNumePozitie(), j.getDescriere(), j.getNumarPosturi(), j.getStatus()
        );
    }
}