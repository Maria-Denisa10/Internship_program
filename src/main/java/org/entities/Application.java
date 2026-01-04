package org.entities;

import jakarta.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name = "applications")
public class Application {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "jobId", nullable = false)
    private Long jobId;

    @Column(name = "numeStudent", nullable = false)
    private String numeStudent;

    @Column(name = "emailStudent", nullable = false)
    private String emailStudent;

    @Column(name = "mesaj")
    private String mesaj;

    @Column(name = "cvFileName")
    private String cvFileName;

    @Column(name = "photoFileName")
    private String photoFileName;

    @Column(name = "createdAt")
    private Timestamp createdAt;

    public Application() {}

    public Long getId() { return id; }
    public Long getJobId() { return jobId; }
    public void setJobId(Long jobId) { this.jobId = jobId; }

    public String getNumeStudent() { return numeStudent; }
    public void setNumeStudent(String numeStudent) { this.numeStudent = numeStudent; }

    public String getEmailStudent() { return emailStudent; }
    public void setEmailStudent(String emailStudent) { this.emailStudent = emailStudent; }

    public String getMesaj() { return mesaj; }
    public void setMesaj(String mesaj) { this.mesaj = mesaj; }

    public String getCvFileName() { return cvFileName; }
    public void setCvFileName(String cvFileName) { this.cvFileName = cvFileName; }

    public String getPhotoFileName() { return photoFileName; }
    public void setPhotoFileName(String photoFileName) { this.photoFileName = photoFileName; }

    public Timestamp getCreatedAt() { return createdAt; }
}