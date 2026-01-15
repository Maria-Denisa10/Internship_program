package org.servlets;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.HttpConstraint;
import jakarta.servlet.annotation.ServletSecurity;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.ejb.JobBean;

import java.io.IOException;

@ServletSecurity(@HttpConstraint(rolesAllowed = {"COMPANIE"}))
@WebServlet(name = "ApplicantsServlet", value = "/ApplicantsServlet")
public class ApplicantsServlet extends HttpServlet {

    @EJB
    private JobBean jobBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String emailCreator = (request.getUserPrincipal() != null)
                ? request.getUserPrincipal().getName()
                : request.getRemoteUser();

        request.setAttribute("jobApplicants", jobBean.findApplicantsGroupedByJobForCreator(emailCreator));
        request.getRequestDispatcher("/WEB-INF/pages/applicants.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String emailCreator = (request.getUserPrincipal() != null)
                ? request.getUserPrincipal().getName()
                : request.getRemoteUser();

        try {
            Long applicationId = Long.parseLong(request.getParameter("applicationId"));
            String action = request.getParameter("action");


            if (!jobBean.isApplicationOwnedByCreator(applicationId, emailCreator)) {
                response.sendError(HttpServletResponse.SC_FORBIDDEN, "Acces interzis.");
                return;
            }

            if ("ACCEPT".equals(action)) {
                String result = jobBean.updateApplicantStatus(applicationId, "ACCEPTED");
                if ("LIMIT_REACHED".equals(result)) {
                    request.getSession().setAttribute("errorMessage",
                            "Nu mai sunt locuri disponibile pentru acest job!");
                }
            } else if ("REJECT".equals(action)) {
                jobBean.updateApplicantStatus(applicationId, "REJECTED");
            } else if ("REMOVE".equals(action)) {
                jobBean.updateApplicantStatus(applicationId, "PENDING");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        response.sendRedirect(request.getContextPath() + "/ApplicantsServlet");
    }
}
