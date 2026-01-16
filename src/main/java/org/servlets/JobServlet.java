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
        String view = request.getParameter("view");
        if ("status".equals(view)) {

            // email student
            String studentEmail = (request.getUserPrincipal() != null)
                    ? request.getUserPrincipal().getName()
                    : request.getRemoteUser();

            // securitate: doar STUDENT
            if (!request.isUserInRole("STUDENT")) {
                response.sendRedirect(request.getContextPath() + "/JobServlet");
                return;
            }

            List<Object[]> statuses =
                    jobBean.getApplicationsStatusForStudent(studentEmail);

            request.setAttribute("statuses", statuses);
            // atribute necesare pentru pageTemplate / menu
            request.setAttribute("jobs", List.of());
            request.setAttribute("appliedMap", new HashMap<Long, Boolean>());
            request.setAttribute("studentEmail", studentEmail);
            request.getRequestDispatcher("/WEB-INF/pages/status_jobs.jsp")
                    .forward(request, response);
            return; // FOARTE IMPORTANT
        }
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

        String emailCreator = (request.getUserPrincipal() != null)
                ? request.getUserPrincipal().getName()
                : request.getRemoteUser();

        String firma;
        if (request.isUserInRole("DEPARTAMENT")) {
            firma = "DEPARTAMENT";
        } else if (request.isUserInRole("COMPANIE")) {
            firma = emailCreator; // filtrare „joburile mele”
        } else {
            firma = request.getParameter("firma");
        }

        try {
            jobBean.createJob(
                    domeniu,
                    firma,
                    perioada,
                    numePozitie,
                    descriere,
                    numarLocuri,
                    emailCreator
            );
        } catch (Exception e) {
            // log în server.log
            e.printStackTrace();

            request.getSession().setAttribute(
                    "errorMessage",
                    "Eroare la crearea jobului. Verifică datele introduse."
            );
        }

        response.sendRedirect(request.getContextPath() + "/JobServlet");
    }


}
