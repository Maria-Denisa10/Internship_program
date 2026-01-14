package org.servlets;

import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.ejb.JobBean;

import java.io.IOException;

@WebServlet(name = "SendMessageServlet", value = "/SendMessageServlet")
public class SendMessageServlet extends HttpServlet {

    @Inject
    private JobBean jobBean;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String expeditorEmail = request.getUserPrincipal().getName();
        String destinatarEmail = request.getParameter("destinatarEmail");
        String titlu = request.getParameter("titlu");
        String continut = request.getParameter("continut");

        // Citim sursa de unde a fost trimis formularul
        String sursa = request.getParameter("sursa");

        try {
            jobBean.trimiteMesaj(expeditorEmail, destinatarEmail, titlu, continut);
            request.getSession().setAttribute("successMessage", "Mesaj trimis!");
        } catch (Exception e) {
            request.getSession().setAttribute("errorMessage", "Eroare: " + e.getMessage());
        }

        // Redirecționare
        if ("messages".equals(sursa)) {
            response.sendRedirect(request.getContextPath() + "/MessagesServlet");
        } else {
            // Dacă sursa este 'applicants' sau lipsește, mergem la pagina de aplicanți
            response.sendRedirect(request.getContextPath() + "/ApplicantsServlet");
        }
    }
}