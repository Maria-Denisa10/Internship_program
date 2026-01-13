package org.servlets;

import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.HttpConstraint;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.ServletSecurity;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import org.common.UserDto;
import org.ejb.UserBean;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

@ServletSecurity(value = @HttpConstraint(rolesAllowed = {"STUDENT"}))
@WebServlet(name = "AccountServlet", value = "/AccountServlet")
@MultipartConfig(
        fileSizeThreshold = 1024 * 1024, // 1MB
        maxFileSize = 1024 * 1024 * 5,    // 5MB
        maxRequestSize = 1024 * 1024 * 10) // 10MB
public class AccountServlet extends HttpServlet {

    @Inject
    UserBean userBean;

    // Definim calea pentru upload-uri (aceeași cu cea din FileDownloadServlet)
    private static final String UPLOAD_BASE_PATH = "C:/uploads/";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Dacă login-ul s-a făcut cu email, getName() returnează email-ul
        String userEmail = request.getUserPrincipal().getName();
        UserDto user = userBean.findByEmail(userEmail);

        if (user != null) {
            request.setAttribute("user", user);
            request.getRequestDispatcher("/WEB-INF/pages/account.jsp").forward(request, response);
        } else {
            response.sendRedirect(request.getContextPath() + "/Login");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Identificăm utilizatorul după email (Principal)
        String userEmail = request.getUserPrincipal().getName();

        // 2. Preluăm datele din formular
        String description = request.getParameter("description");
        String m1 = request.getParameter("medieAn1");
        String m2 = request.getParameter("medieAn2");
        String m3 = request.getParameter("medieAn3");
        String m4 = request.getParameter("medieAn4");

        // 3. Gestionăm upload-ul de fișier
        Part filePart = request.getPart("cvFile");
        String fileName = null;

        if (filePart != null && filePart.getSize() > 0) {
            // Creăm un nume de fișier curat (înlocuim caracterele speciale din email)
            String safeEmail = userEmail.replaceAll("[^a-zA-Z0-9]", "_");
            fileName = safeEmail + "_CV.pdf";

            File uploadDir = new File(UPLOAD_BASE_PATH);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }

            File fileToSave = new File(uploadDir, fileName);
            try (InputStream input = filePart.getInputStream()) {
                Files.copy(input, fileToSave.toPath(), StandardCopyOption.REPLACE_EXISTING);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        // 4. Salvăm în baza de date folosind email-ul ca cheie de identificare
        userBean.updateProfile(userEmail, description, fileName, m1, m2, m3, m4);

        response.sendRedirect(request.getContextPath() + "/AccountServlet?success=true");
    }
}