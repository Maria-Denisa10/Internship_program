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

@DeclareRoles({"COMPANIE", "DEPARTAMENT"})
@ServletSecurity(value = @HttpConstraint(rolesAllowed = {"COMPANIE", "DEPARTAMENT"}))
@WebServlet(name = "AllJobsServlet", value = "/AllJobsServlet")
public class AllJobsServlet extends HttpServlet {

    @Inject
    private JobBean jobBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Folosim metoda ta care returnează tot: SELECT j FROM JobPractica j
        List<JobDto> allJobs = jobBean.findAllJobs();
        request.setAttribute("jobs", allJobs);

        // Trimitem datele către o pagină nouă
        request.getRequestDispatcher("/WEB-INF/pages/all_jobs_list.jsp").forward(request, response);
    }
}