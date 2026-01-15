package org.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "job_practica")
public class JobPractica {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "domeniu", nullable = false)
    private String domeniu;

    @Column(name = "firma", nullable = false)
    private String firma;

    @Column(name = "perioada",nullable = false)
    private String perioada;

    @Column(name = "numepozitie", nullable = false)
    private String numePozitie;

    @Column(name = "descriere")
    private String descriere;

    @Column(name = "numarPosturi")
    private Integer numarPosturi;

    @Column(name = "status")
    private String status = "PENDING"; // Valori posibile: PENDING, ACCEPTED, REJECTED

    @Column(name = "creatorEmail")
    private String creatorEmail;

    public String getCreatorEmail() {
        return creatorEmail;
    }

    public void setCreatorEmail(String creatorEmail) {
        this.creatorEmail = creatorEmail;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }


    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getDomeniu() {
        return domeniu;
    }

    public void setDomeniu(String domeniu) {
        this.domeniu = domeniu;
    }


    public String getNumePozitie() {
        return numePozitie;
    }

    public void setNumePozitie(String numePozitie) {
        this.numePozitie = numePozitie;
    }
    public String getDescriere() {
        return descriere;
    }

    public void setDescriere(String descriere) {
        this.descriere = descriere;
    }

    public String getFirma() {
        return firma;
    }

    public void setFirma(String firma) {
        this.firma = firma;
    }

    public String getPerioada() {
        return perioada;
    }


    public void setPerioada(String perioada) {
        this.perioada = perioada;
    }
    public Integer getNumarPosturi() {
        return numarPosturi;
    }
    public void setNumarPosturi(Integer numarPosturi) {
        this.numarPosturi = numarPosturi;
    }

    public JobPractica() {

    }

}