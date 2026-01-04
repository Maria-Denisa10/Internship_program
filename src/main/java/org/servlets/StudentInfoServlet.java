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

        // Get the ID from the URL: ?applicationId=XXX
        String idParam = request.getParameter("applicationId");

        if (idParam == null || idParam.trim().isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/ApplicantsServlet");
            return;
        }

        try {
            Long applicationId = Long.parseLong(idParam);
            ApplicantDto student = jobBean.findApplicantByApplicationId(applicationId);

            if (student == null) {
                response.sendRedirect(request.getContextPath() + "/ApplicantsServlet");
                return;
            }

            // Set the student object for student_info.jsp
            request.setAttribute("student", student);
            request.getRequestDispatcher("/WEB-INF/pages/student_info.jsp").forward(request, response);

        } catch (NumberFormatException ex) {
            response.sendRedirect(request.getContextPath() + "/ApplicantsServlet");
        }
    }
}