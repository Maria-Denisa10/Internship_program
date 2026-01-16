package org.servlets;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.ejb.JobBean;
import org.entities.User;

import java.io.IOException;
import java.util.List;

@WebServlet("/status-jobs")
public class StatusJobsServlet extends HttpServlet {

    @EJB
    private JobBean jobBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null) {
            response.sendRedirect("login");
            return;
        }

        User user = (User) session.getAttribute("user");
        if (user == null) {
            response.sendRedirect("login");
            return;
        }

        String email = user.getEmail();

        // 🔒 STUDENT = nu companie, nu departament
        boolean isStudent =
                email != null &&
                        !email.contains("@companie") &&
                        !email.contains("@ulbsibiu");

        if (!isStudent) {
            response.sendRedirect("dashboard");
            return;
        }

        // 🔎 statusurile aplicațiilor studentului
        List<Object[]> statuses =
                jobBean.getApplicationsStatusForStudent(email);

        request.setAttribute("statuses", statuses);
        request.getRequestDispatcher("/WEB-INF/pages/status_jobs.jsp")
                .forward(request, response);
    }
}