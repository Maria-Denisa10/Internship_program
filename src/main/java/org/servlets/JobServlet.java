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

        // păstrăm funcționalitatea colegului: doar joburi disponibile
        List<JobDto> jobs = jobBean.findAvailableJobs();

        request.setAttribute("jobs", jobs);
        request.getRequestDispatcher("/WEB-INF/pages/dashboard.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String domeniu = request.getParameter("domeniu");
        String perioada = request.getParameter("perioada");
        String numePozitie = request.getParameter("numePozitie");
        String descriere = request.getParameter("descriere");

        String firma;
        if (request.isUserInRole("DEPARTAMENT")) {
            firma = "DEPARTAMENT"; // funcționalitatea ta
        } else {
            firma = request.getParameter("firma");
        }

        Integer numarLocuri;
        try {
            numarLocuri = Integer.parseInt(request.getParameter("numarLocuri"));
        } catch (NumberFormatException e) {
            numarLocuri = 1;
        }

        // mai corect decât getRemoteUser în multe setări
        String emailCreator = (request.getUserPrincipal() != null)
                ? request.getUserPrincipal().getName()
                : request.getRemoteUser();

        try {
            jobBean.createJob(domeniu, firma, perioada, numePozitie, descriere, numarLocuri, emailCreator);
        } catch (SecurityException e) {
            e.printStackTrace();
            // opțional: poți trimite un mesaj de eroare în JSP
            // response.sendRedirect(request.getContextPath() + "/JobServlet?error=not_allowed");
            // return;
        }

        response.sendRedirect(request.getContextPath() + "/JobServlet");
    }
}
