package org.entities;

import jakarta.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name = "repartizari_departament")
public class RepartizareDepartament {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String email;

    @Column(name = "numeStudent")
    private String numeStudent;

    @Column(name = "jobId")
    private Long jobId;

    private String domeniu;

    @Column(name = "createdAt")
    private Timestamp createdAt;

    public RepartizareDepartament() {}

    // getters / setters
    public Long getId() { return id; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getNumeStudent() { return numeStudent; }
    public void setNumeStudent(String numeStudent) { this.numeStudent = numeStudent; }

    public Long getJobId() { return jobId; }
    public void setJobId(Long jobId) { this.jobId = jobId; }

    public String getDomeniu() { return domeniu; }
    public void setDomeniu(String domeniu) { this.domeniu = domeniu; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }
}
