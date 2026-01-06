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
    private String status;

    // ACTUALIZARE: Am adăugat al 8-lea parametru: String status
    public JobDto(Long id, String domeniu, String firma, String perioada,
                  String numePozitie, String descriere, Integer numarLocuri, String status) {
        this.id = id;
        this.domeniu = domeniu;
        this.firma = firma;
        this.perioada = perioada;
        this.numePozitie = numePozitie;
        this.descriere = descriere;
        this.numarLocuri = numarLocuri;
        this.status = status;
    }

    public Long getId() { return id; }
    public String getDomeniu() { return domeniu; }
    public String getFirma() { return firma; }
    public String getPerioada() { return perioada; }
    public String getNumePozitie() { return numePozitie; }
    public String getDescriere() { return descriere; }
    public Integer getNumarLocuri() { return numarLocuri; }
    public String getStatus() { return status; }
}