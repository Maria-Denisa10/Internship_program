package org.common;

import java.io.Serializable;

public class ApplicantDto implements Serializable {

    private Long applicationId;
    private Long jobId;
    private String jobName;

    private String numeStudent;
    private String emailStudent;
    private String mesaj;

    private String cvFileName;
    private String photoFileName; // va fi null până adăugăm upload foto

    public ApplicantDto(Long applicationId,
                        Long jobId,
                        String jobName,
                        String numeStudent,
                        String emailStudent,
                        String mesaj,
                        String cvFileName,
                        String photoFileName) {

        this.applicationId = applicationId;
        this.jobId = jobId;
        this.jobName = jobName;
        this.numeStudent = numeStudent;
        this.emailStudent = emailStudent;
        this.mesaj = mesaj;
        this.cvFileName = cvFileName;
        this.photoFileName = photoFileName;
    }

    public Long getApplicationId() {
        return applicationId;
    }

    public Long getJobId() {
        return jobId;
    }

    public String getJobName() {
        return jobName;
    }

    public String getNumeStudent() {
        return numeStudent;
    }

    public String getEmailStudent() {
        return emailStudent;
    }

    public String getMesaj() {
        return mesaj;
    }

    public String getCvFileName() {
        return cvFileName;
    }

    public String getPhotoFileName() {
        return photoFileName;
    }
}