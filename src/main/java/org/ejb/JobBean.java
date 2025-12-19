package org.ejb;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.common.JobDto;
import org.entities.JobPractica;
import java.util.List;
import java.util.stream.Collectors;

@Stateless
public class JobBean {

    @PersistenceContext
    private EntityManager em;

    public List<JobDto> findAllJobs() {
        List<JobPractica> entities = em.createQuery("SELECT j FROM JobPractica j", JobPractica.class).getResultList();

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
        em.persist(entity);
    }
}