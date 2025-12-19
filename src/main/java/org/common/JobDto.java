package org.common;

import java.io.Serializable;

public class JobDto implements Serializable {
    private Long id;
    private String domeniu;
    private String firma;
    private String perioada;
    private String numePozitie;
    private String descriere;
    private Integer numarLocuri;


    public JobDto(Long id, String domeniu, String firma, String perioada, String numePozitie, String descriere, Integer numarLocuri) {
        this.id = id;
        this.domeniu = domeniu;
        this.firma = firma;
        this.perioada = perioada;
        this.numePozitie = numePozitie;
        this.descriere = descriere;
        this.numarLocuri = numarLocuri;
    }

    public Long getId() { return id; }
    public String getDomeniu() { return domeniu; }
    public String getFirma() { return firma; }
    public String getPerioada() { return perioada; }
    public String getNumePozitie() { return numePozitie; }
    public String getDescriere() { return descriere; }
    public Integer getNumarLocuri() { return numarLocuri; }
}