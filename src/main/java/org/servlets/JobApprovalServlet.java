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
@ServletSecurity(value = @HttpConstraint(rolesAllowed = {"DEPARTAMENT"}))
@WebServlet(name = "JobApprovalServlet", value = "/JobApprovalServlet")
public class JobApprovalServlet extends HttpServlet {
    @EJB
    private JobBean jobBean;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("jobs", jobBean.findAllJobs());
        request.getRequestDispatcher("/WEB-INF/pages/job_approval.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Long jobId = Long.parseLong(request.getParameter("jobId"));
        String action = request.getParameter("action"); // "ACCEPT" sau "REJECT"

        if ("ACCEPT".equals(action)) {
            jobBean.updateJobStatus(jobId, "ACCEPTED");
        } else {
            jobBean.updateJobStatus(jobId, "REJECTED");
        }
        response.sendRedirect(request.getContextPath() + "/JobApprovalServlet");
    }
}