package org.servlets;

import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.common.UserDto;
import org.ejb.UserBean;

import java.io.IOException;

@WebServlet(name = "AccountServlet", value = "/AccountServlet")
public class AccountServlet extends HttpServlet {

    @Inject
    UserBean userBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {


        String username = request.getUserPrincipal().getName();


        UserDto user = userBean.findByUsername(username);


        request.setAttribute("user", user);


        if (request.isUserInRole("ADMIN")) {

            request.getRequestDispatcher("/WEB-INF/pages/admin/account.jsp")
                    .forward(request, response);

        } else if (request.isUserInRole("DEPARTAMENT")) {

            request.getRequestDispatcher("/WEB-INF/pages/departament/account.jsp")
                    .forward(request, response);

        } else if (request.isUserInRole("STUDENT")) {

            request.getRequestDispatcher("/WEB-INF/pages/student/account.jsp")
                    .forward(request, response);

        } else if (request.isUserInRole("COMPANIE")) {

            request.getRequestDispatcher("/WEB-INF/pages/company/account.jsp")
                    .forward(request, response);

        } else {

            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Rol necunoscut");
        }
    }
}
