package org.entities;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "users")
public class User implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(unique = true)
    private String email;

    @Column(name = "DESCRIPTION", length = 1000)
    private String description;

    @Column(name = "CV_FILE_NAME")
    private String cvFileName;

    private String medieAn1;
    private String medieAn2;
    private String medieAn3;
    private String medieAn4;



    public User() {}
    public String getMedieAn4() {
        return medieAn4;
    }
    public void setMedieAn4(String medieAn4) {
        this.medieAn4 = medieAn4;
    }
    public String getMedieAn3() {
        return medieAn3;
    }
    public void setMedieAn3(String medieAn3) {
        this.medieAn3 = medieAn3;
    }

    public String getMedieAn2() {
        return medieAn2;
    }
    public void setMedieAn2(String medieAn2) {
        this.medieAn2 = medieAn2;
    }

    public String getMedieAn1() {
        return medieAn1;
    }

    public void setMedieAn1(String medieAn1) {
        this.medieAn1 = medieAn1;
    }

    public void setCvFileName(String cvFileName) {
        this.cvFileName = cvFileName;
    }
    public String getCvFileName() {
        return cvFileName;
    }
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
}