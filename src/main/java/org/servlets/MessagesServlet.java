package org.servlets;

import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.common.MesajDto;
import org.ejb.JobBean;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "MessagesServlet", value = "/MessagesServlet")
public class MessagesServlet extends HttpServlet {

    @Inject
    private JobBean jobBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Obținem email-ul studentului logat din mediul de securitate
        String loggedInUserEmail = request.getUserPrincipal().getName();

        // Luăm mesajele din Bean
        List<MesajDto> mesaje = jobBean.getMesajePentruUtilizator(loggedInUserEmail);

        request.setAttribute("mesaje", mesaje);
        request.getRequestDispatcher("/WEB-INF/pages/messages.jsp").forward(request, response);
    }
}