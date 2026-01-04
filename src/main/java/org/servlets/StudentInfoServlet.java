package org.servlets;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.common.ApplicantDto;
import org.ejb.JobBean;

import java.io.IOException;

@WebServlet(name = "StudentInfoServlet", value = "/StudentInfoServlet")
public class StudentInfoServlet extends HttpServlet {

    @EJB
    private JobBean jobBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idParam = request.getParameter("applicationId");
        if (idParam == null) {
            response.sendRedirect(request.getContextPath() + "/ApplicantsServlet");
            return;
        }

        Long applicationId;
        try {
            applicationId = Long.parseLong(idParam);
        } catch (NumberFormatException ex) {
            response.sendRedirect(request.getContextPath() + "/ApplicantsServlet");
            return;
        }

        ApplicantDto student = jobBean.findApplicantByApplicationId(applicationId);
        if (student == null) {
            response.sendRedirect(request.getContextPath() + "/ApplicantsServlet");
            return;
        }

        request.setAttribute("student", student);
        request.getRequestDispatcher("/WEB-INF/pages/student_info.jsp").forward(request, response);
    }
}