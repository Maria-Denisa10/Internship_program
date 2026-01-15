package org.servlets;

import jakarta.annotation.security.DeclareRoles;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.HttpConstraint;
import jakarta.servlet.annotation.ServletSecurity;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.Map;
import java.util.HashMap;

import org.common.JobDto;
import org.ejb.JobBean;

import java.io.IOException;
import java.util.List;

@DeclareRoles({"STUDENT","COMPANIE","DEPARTAMENT"})
@ServletSecurity(value = @HttpConstraint(rolesAllowed = {"STUDENT", "COMPANIE","DEPARTAMENT"}))
@WebServlet(name = "JobServlet", value = "/JobServlet")
public class JobServlet extends HttpServlet {

    @Inject
    private JobBean jobBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String emailCreator = (request.getUserPrincipal() != null)
                ? request.getUserPrincipal().getName()
                : request.getRemoteUser();

        List<JobDto> jobs;

        if (request.isUserInRole("STUDENT")) {
            jobs = jobBean.findAvailableJobs();

        } else if (request.isUserInRole("COMPANIE")) {
            jobs = jobBean.findJobsForCompany(emailCreator);
        } else {
            jobs = jobBean.findAllJobs();
        }

        request.setAttribute("jobs", jobs);
        if (request.isUserInRole("STUDENT")) {

            String studentEmail = emailCreator;
            Map<Long, Boolean> appliedMap = new HashMap<>();

            for (JobDto job : jobs) {
                boolean applied = jobBean.hasPendingApplication(job.getId(), studentEmail);
                appliedMap.put(job.getId(), applied);
            }

            request.setAttribute("appliedMap", appliedMap);
            request.setAttribute("studentEmail", studentEmail);
        }

        if (request.isUserInRole("STUDENT")) {
            String studentEmail = emailCreator;
            request.setAttribute("studentEmail", studentEmail);
        }

        request.getRequestDispatcher("/WEB-INF/pages/dashboard.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String domeniu = request.getParameter("domeniu");
        String perioada = request.getParameter("perioada");
        String numePozitie = request.getParameter("numePozitie");
        String descriere = request.getParameter("descriere");

        Integer numarLocuri;
        try {
            numarLocuri = Integer.parseInt(request.getParameter("numarLocuri"));
        } catch (NumberFormatException e) {
            numarLocuri = 1;
        }

        // email-ul creatorului
        String emailCreator = (request.getUserPrincipal() != null)
                ? request.getUserPrincipal().getName()
                : request.getRemoteUser();

        // firma setată în funcție de rol
        String firma;
        if (request.isUserInRole("DEPARTAMENT")) {
            firma = "DEPARTAMENT";
        } else if (request.isUserInRole("COMPANIE")) {
            firma = emailCreator; // ca să putem filtra "joburile mele"
        } else {
            firma = request.getParameter("firma");
        }

        try {
            jobBean.createJob(domeniu, firma, perioada, numePozitie, descriere, numarLocuri, emailCreator);
        } catch (SecurityException e) {
            e.printStackTrace();
        }

        response.sendRedirect(request.getContextPath() + "/JobServlet");
    }

}
