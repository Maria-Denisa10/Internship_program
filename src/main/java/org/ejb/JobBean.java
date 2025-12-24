package org.ejb;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.common.JobDto;
import org.entities.JobPractica;
import org.entities.Candidatura;
import java.util.List;
import java.util.stream.Collectors;

@Stateless
public class JobBean {

    @PersistenceContext
    private EntityManager em;

    public List<JobDto> findAllJobs() {
        // Fetches all job entities from the database
        List<JobPractica> entities = em.createQuery("SELECT j FROM JobPractica j", JobPractica.class).getResultList();

        // Maps entities to DTOs for the view layer
        return entities.stream().map(j -> new JobDto(
                j.getId(),
                j.getDomeniu(),
                j.getFirma(),
                j.getPerioada(),
                j.getNumePozitie(),
                j.getDescriere(),
                j.getNumarPosturi()
        )).collect(Collectors.toList());
    }

    public void createJob(String domeniu, String firma, String perioada, String nume, String desc, Integer locuri) {
        JobPractica entity = new JobPractica();
        entity.setDomeniu(domeniu);
        entity.setFirma(firma);
        entity.setPerioada(perioada);
        entity.setNumePozitie(nume);
        entity.setDescriere(desc);
        entity.setNumarPosturi(locuri);
        em.persist(entity); // Saves the new job to the database
    }

    public JobDto findById(Long jobId) {
        // Finds a specific job by its ID to display on the Apply page
        JobPractica job = em.find(JobPractica.class, jobId);
        if (job == null) return null;

        return new JobDto(
                job.getId(),
                job.getDomeniu(),
                job.getFirma(),
                job.getPerioada(),
                job.getNumePozitie(),
                job.getDescriere(),
                job.getNumarPosturi()
        );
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
}