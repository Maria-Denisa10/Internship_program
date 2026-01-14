package org.entities;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "mesaje") // Numele tabelului din baza de date
public class Mesaj {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "expeditor_email", nullable = false)
    private String expeditorEmail;

    @Column(name = "destinatar_email", nullable = false)
    private String destinatarEmail;

    private String titlu;

    @Column(columnDefinition = "TEXT") // Permite mesaje mai lungi
    private String continut;

    @Column(name = "data_trimitere")
    private LocalDateTime dataTrimitere;



    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getExpeditorEmail() { return expeditorEmail; }
    public void setExpeditorEmail(String expeditorEmail) { this.expeditorEmail = expeditorEmail; }

    public String getDestinatarEmail() { return destinatarEmail; }
    public void setDestinatarEmail(String destinatarEmail) { this.destinatarEmail = destinatarEmail; }

    public String getTitlu() { return titlu; }
    public void setTitlu(String titlu) { this.titlu = titlu; }

    public String getContinut() { return continut; }
    public void setContinut(String continut) { this.continut = continut; }

    public LocalDateTime getDataTrimitere() { return dataTrimitere; }
    public void setDataTrimitere(LocalDateTime dataTrimitere) { this.dataTrimitere = dataTrimitere; }
}