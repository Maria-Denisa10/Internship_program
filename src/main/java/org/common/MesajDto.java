package org.common;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class MesajDto {
    private Long id;
    private String expeditorEmail;
    private String destinatarEmail;
    private String titlu;
    private String continut;
    private LocalDateTime dataTrimitere;

    public MesajDto(Long id, String expeditorEmail, String destinatarEmail, String titlu, String continut, LocalDateTime dataTrimitere) {
        this.id = id;
        this.expeditorEmail = expeditorEmail;
        this.destinatarEmail = destinatarEmail;
        this.titlu = titlu;
        this.continut = continut;
        this.dataTrimitere = dataTrimitere;
    }

    // Getters
    public Long getId() { return id; }
    public String getExpeditorEmail() { return expeditorEmail; }
    public String getDestinatarEmail() { return destinatarEmail; }
    public String getTitlu() { return titlu; }
    public String getContinut() { return continut; }
    public LocalDateTime getDataTrimitere() { return dataTrimitere; }

    // Metodă utilizata pentru a afișa data
    public String getFormattedDate() {
        if (dataTrimitere == null) return "";
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
        return dataTrimitere.format(formatter);
    }
}