package org.servlets;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.HttpConstraint;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.ServletSecurity;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import org.ejb.UserBean;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

@ServletSecurity(value = @HttpConstraint(rolesAllowed = {"DEPARTAMENT"}))
@WebServlet(name = "ImportUsersServlet", value = "/ImportUsersServlet")
@MultipartConfig
public class ImportUsersServlet extends HttpServlet {

    @EJB
    UserBean userBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("importedUsers", userBean.findAllUsers());


        request.getRequestDispatcher("/WEB-INF/pages/import_users.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Part filePart = request.getPart("file");
        List<String[]> importedUsers = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(filePart.getInputStream()))) {
            String line;

            while ((line = reader.readLine()) != null) {

                String lineTrim = line.trim();
                if (lineTrim.isEmpty()) {
                    continue;
                }

                String lower = lineTrim.toLowerCase();
                if (lower.startsWith("username")
                        || lower.startsWith("nume")
                        || lower.startsWith("email")) {
                    continue; // sari peste antet
                }

                String[] data = lineTrim.split("[,;]");

                if (data.length < 3) {
                    continue; // linie invalidă
                }

                String nume   = data[0].trim();
                String email  = data[1].trim();
                String parola = data[2].trim();

                String m1 = data.length > 3 ? data[3].trim() : "";
                String m2 = data.length > 4 ? data[4].trim() : "";
                String m3 = data.length > 5 ? data[5].trim() : "";
                String m4 = data.length > 6 ? data[6].trim() : "";

                userBean.importStudent(nume, email, parola, m1, m2, m3, m4);
            }


            request.setAttribute("importedUsers", importedUsers);

            request.setAttribute(
                    "successMessage",
                    "Import realizat cu succes! Studenții au fost adăugați în sistem."
            );

        } catch (Exception e) {
            Throwable root = e;
            while (root.getCause() != null) root = root.getCause();

            e.printStackTrace();           // în server log
            request.setAttribute("error",
                    "Eroare la procesarea fișierului CSV: " + root.getClass().getName() + " - " + root.getMessage());
        }


        request.getRequestDispatcher("/WEB-INF/pages/import_users.jsp").forward(request, response);
    }

}