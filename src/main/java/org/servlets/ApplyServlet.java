package org.servlets;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.common.JobDto;
import org.ejb.JobBean;
import java.io.IOException;


@WebServlet(name = "ApplyServlet", value = "/ApplyServlet")
@MultipartConfig
public class ApplyServlet extends HttpServlet {

    @EJB
    private JobBean jobBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String jobIdStr = request.getParameter("jobId");
        if (jobIdStr != null) {
            try {
                Long jobId = Long.parseLong(jobIdStr);
                JobDto job = jobBean.findById(jobId);
                request.setAttribute("job", job);
            } catch (NumberFormatException e) {
                // Handle error if ID is not a number
            }
        }

        request.getRequestDispatcher("/WEB-INF/pages/apply.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            Long jobId = Long.parseLong(request.getParameter("jobId"));
            String numeStudent = request.getParameter("numeStudent");
            String emailStudent = request.getParameter("emailStudent");
            String mesaj = request.getParameter("mesaj");

            String cvFileName = "uploads/" + emailStudent + "_cv.pdf";

            jobBean.createApplication(jobId, numeStudent, emailStudent, cvFileName, mesaj);


            response.sendRedirect(request.getContextPath() + "/JobServlet");

        } catch (Exception e) {
            response.sendRedirect(request.getContextPath() + "/JobServlet");
        }
    }
}