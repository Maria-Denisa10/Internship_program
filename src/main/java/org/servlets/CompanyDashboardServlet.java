package org.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.HttpConstraint;
import jakarta.servlet.annotation.ServletSecurity;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@ServletSecurity(value = @HttpConstraint(rolesAllowed = {"COMPANIE"}))
@WebServlet(name = "CompanyDashboardServlet", value = "/CompanyDashboardServlet")
public class CompanyDashboardServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        // 1. Pregatire Date User
        UserCompany mockUser = new UserCompany("Tech Solutions SRL", "contact@tech.ro", "Ion Popescu");
        req.setAttribute("user", mockUser);

        // 2. Pregatire Lista Joburi
        List<JobDto> jobs = new ArrayList<>();

        JobDto job1 = new JobDto(1L, "Java Junior Developer", "Cautam student pasionat...", 5, new Date(), new Date());
        job1.setStatus_departament("APPROVED");
        job1.getApplicants().add(new ApplicantDto(101L, "Mihai Ionescu", "mihai@student.ro", "PENDING"));
        job1.getApplicants().add(new ApplicantDto(102L, "Elena Radu", "elena@student.ro", "ACCEPTED"));
        jobs.add(job1);

        JobDto job2 = new JobDto(2L, "Frontend Intern", "Vue.js si CSS...", 2, new Date(), new Date());
        job2.setStatus_departament("PENDING");
        jobs.add(job2);

        req.setAttribute("jobList", jobs);

        // 3. Pregatire Studenti de Notat
        List<StudentGradeDto> studentsToGrade = new ArrayList<>();

        // AICI ERA PROBLEMA: Am adaugat si emailul "elena@student.ro" in constructor
        studentsToGrade.add(new StudentGradeDto("Elena Radu", "elena@student.ro", "Java Junior", "Informatica", 0, 501L));

        req.setAttribute("acceptedStudentsList", studentsToGrade);

        // 4. Forward spre JSP
        req.getRequestDispatcher("/WEB-INF/pages/cont_companie.jsp").forward(req, resp);
    }

    // =============================================================
    // CLASE DTO (Data Transfer Objects)
    // =============================================================

    public static class UserCompany {
        private String companyName;
        private String email;
        private String contactPerson;

        public UserCompany(String n, String e, String c) {
            this.companyName = n;
            this.email = e;
            this.contactPerson = c;
        }

        public String getCompanyName() { return companyName; }
        public String getEmail() { return email; }
        public String getContactPerson() { return contactPerson; }
    }

    public static class JobDto {
        private Long id;
        private String title;
        private String description;
        private String status_departament;
        private int seats;
        private Date startDate;
        private Date deadlineDate;
        private List<ApplicantDto> applicants = new ArrayList<>();

        public JobDto(Long id, String t, String d, int s, Date start, Date dead) {
            this.id = id;
            this.title = t;
            this.description = d;
            this.seats = s;
            this.startDate = start;
            this.deadlineDate = dead;
        }

        public Long getId() { return id; }
        public String getTitle() { return title; }
        public String getDescription() { return description; }
        public int getSeats() { return seats; }
        public String getStatus_departament() { return status_departament; }
        public void setStatus_departament(String s) { this.status_departament = s; }
        public Date getStartDate() { return startDate; }
        public Date getDeadlineDate() { return deadlineDate; }
        public List<ApplicantDto> getApplicants() { return applicants; }
    }

    public static class ApplicantDto {
        private Long id;
        private Long studentId = 99L;
        private String studentName;
        private String studentEmail;
        private String status;

        public ApplicantDto(Long id, String n, String e, String s) {
            this.id = id;
            this.studentName = n;
            this.studentEmail = e;
            this.status = s;
        }

        public Long getId() { return id; }
        public Long getStudentId() { return studentId; }
        public String getStudentName() { return studentName; }
        public String getStudentEmail() { return studentEmail; }
        public String getStatus() { return status; }
    }

    public static class StudentGradeDto {
        private String studentName;
        private String studentEmail; // AM ADAUGAT ACEST CAMP
        private String jobTitle;
        private String department;
        private int grade;
        private Long applicationId;

        // Am actualizat constructorul sa primeasca email
        public StudentGradeDto(String n, String e, String j, String d, int g, Long appId) {
            this.studentName = n;
            this.studentEmail = e;
            this.jobTitle = j;
            this.department = d;
            this.grade = g;
            this.applicationId = appId;
        }

        public String getStudentName() { return studentName; }

        // AM ADAUGAT ACEST GETTER (Obligatoriu pentru eroarea ta)
        public String getStudentEmail() { return studentEmail; }

        public String getJobTitle() { return jobTitle; }
        public String getDepartment() { return department; }
        public int getGrade() { return grade; }
        public Long getApplicationId() { return applicationId; }
    }
}