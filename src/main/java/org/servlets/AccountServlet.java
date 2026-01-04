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
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String loggedInUser = request.getUserPrincipal().getName();
        UserDto user = userBean.findByUsername(loggedInUser);

        request.setAttribute("user", user);
        request.getRequestDispatcher("/WEB-INF/pages/account.jsp").forward(request, response);
    }
}