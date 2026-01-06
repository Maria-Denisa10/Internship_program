package org.common;



public class UserDto {
    private Long id;
    private String username;
    private String email;
    private String description;
    private String cvFileName;
    private String medieAn1, medieAn2, medieAn3, medieAn4;

    public UserDto(Long id, String username, String email, String description, String cvFileName,
                   String medieAn1, String medieAn2, String medieAn3, String medieAn4) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.description = description;
        this.cvFileName = cvFileName;
        this.medieAn1 = medieAn1;
        this.medieAn2 = medieAn2;
        this.medieAn3 = medieAn3;
        this.medieAn4 = medieAn4;
    }


    public String getMedieAn1() { return medieAn1; }
    public String getMedieAn2() { return medieAn2; }
    public String getMedieAn3() { return medieAn3; }
    public String getMedieAn4() { return medieAn4; }
    public Long getId() { return id; }

    public String getUsername() { return username; }

    public String getEmail() { return email;}
    public String getDescription() { return description; }

    public String getCvFileName() { return cvFileName; }
}