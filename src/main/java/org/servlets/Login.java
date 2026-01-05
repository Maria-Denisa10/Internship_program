package org.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "Login", value = "/Login")
public class Login extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        if (request.getUserPrincipal() != null) {
            response.sendRedirect(request.getContextPath() + "/JobServlet");
        } else {
            request.getRequestDispatcher("/WEB-INF/pages/login.jsp")
                    .forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String user = request.getParameter("username");
        String pass = request.getParameter("password");

        try {
            request.login(user, pass);


            if (user.endsWith("@admin")) {
                // response.sendRedirect(request.getContextPath() + "/admin/AdminDashboard");

            } else if (user.endsWith("@departament")) {

                // response.sendRedirect(request.getContextPath() + "/departament/DepartamentHome");

            } else if (user.endsWith("@ulbsibiu")) {

                // response.sendRedirect(request.getContextPath() + "/student/StudentHome");

            } else {

                // response.sendRedirect(request.getContextPath() + "/company/CompanyHome");
            }

            response.sendRedirect(request.getContextPath() + "/JobServlet");

        } catch (ServletException e) {
            request.setAttribute("error", "Utilizator sau parolă incorectă");
            request.getRequestDispatcher("/WEB-INF/pages/login.jsp")
                    .forward(request, response);
        }
    }
}
