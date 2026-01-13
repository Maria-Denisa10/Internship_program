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
        List<Object[]> existingUsers = userBean.getAllImportedStudents();

        request.setAttribute("importedUsers", existingUsers);

        request.getRequestDispatcher("/WEB-INF/pages/import_users.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Part filePart = request.getPart("file");
        List<String[]> importedUsers = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(filePart.getInputStream()))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] data = line.split("[,;]");
                if (data.length >= 3) {
                    String nume = data[0].trim();
                    String email = data[1].trim();
                    String parola = data[2].trim();

                    userBean.importStudent(nume, email, parola);

                    importedUsers.add(new String[]{nume, email});
                }
            }
            request.setAttribute("importedUsers", importedUsers);

        } catch (Exception e) {
            request.setAttribute("error", "Eroare la procesarea fișierului CSV: " + e.getMessage());
        }

        request.getRequestDispatcher("/WEB-INF/pages/import_users.jsp").forward(request, response);
    }
}