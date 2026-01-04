package org.common;

import java.io.Serializable;
import java.util.List;

public class JobApplicantsDto implements Serializable {

    private JobDto job;
    private List<ApplicantDto> applicants;

    public JobApplicantsDto(JobDto job, List<ApplicantDto> applicants) {
        this.job = job;
        this.applicants = applicants;
    }

    public JobDto getJob() {
        return job;
    }

    public List<ApplicantDto> getApplicants() {
        return applicants;
    }
}