package org.servlets;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.ejb.JobBean;

import java.io.IOException;

@WebServlet(name = "ApplicantsServlet", value = "/ApplicantsServlet")
public class ApplicantsServlet extends HttpServlet {

    @EJB
    private JobBean jobBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("jobApplicants", jobBean.findApplicantsGroupedByJob());
        request.getRequestDispatcher("/WEB-INF/pages/applicants.jsp").forward(request, response);
    }
}