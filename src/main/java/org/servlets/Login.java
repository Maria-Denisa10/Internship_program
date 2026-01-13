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

        // Dacă utilizatorul este deja logat, îl trimitem direct la pagina corespunzătoare rolului
        if (request.getUserPrincipal() != null) {
            redirectUserByRole(request, response);
        } else {
            request.getRequestDispatcher("/WEB-INF/pages/login.jsp")
                    .forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String emailInput = request.getParameter("email");
        String pass = request.getParameter("password");

        try {
            request.login(emailInput, pass);

            // După login reușit, redirecționăm în funcție de rol
            redirectUserByRole(request, response);

        } catch (ServletException e) {
            request.setAttribute("error", "Email sau parolă incorectă");
            request.getRequestDispatcher("/WEB-INF/pages/login.jsp").forward(request, response);
        }
    }

    /**
     * Metodă helper pentru a gestiona logica de redirecționare în funcție de permisiuni.
     */
    private void redirectUserByRole(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        if (request.isUserInRole("DEPARTAMENT")) {
            response.sendRedirect(request.getContextPath() + "/JobApprovalServlet");
        } else if (request.isUserInRole("COMPANIE")) {
            response.sendRedirect(request.getContextPath() + "/CompanyDashboardServlet");
        } else if (request.isUserInRole("STUDENT")) {
            response.sendRedirect(request.getContextPath() + "/JobServlet");

        } else {
            // Implicit pentru STUDENT sau alte roluri
            response.sendRedirect(request.getContextPath() + "/JobServlet");
        }
    }
}