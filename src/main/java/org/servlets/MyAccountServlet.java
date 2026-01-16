package org.servlets;

import jakarta.annotation.security.DeclareRoles;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.HttpConstraint;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.ServletSecurity;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import org.common.UserDto;
import org.ejb.UserBean;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;


@DeclareRoles({ "DEPARTAMENT"})
@ServletSecurity(value = @HttpConstraint(rolesAllowed = { "DEPARTAMENT"}))
@WebServlet(name = "MyAccountServlet", value = "/MyAccount")
@MultipartConfig(
        fileSizeThreshold = 1024 * 1024 * 1, // 1MB
        maxFileSize = 1024 * 1024 * 10,      // 10MB
        maxRequestSize = 1024 * 1024 * 15     // 15MB
)
public class MyAccountServlet extends HttpServlet {

    @EJB
    private UserBean userBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String email = request.getUserPrincipal().getName();
        UserDto user = userBean.findByEmail(email);
        request.setAttribute("user", user);
        request.getRequestDispatcher("/WEB-INF/pages/my_account.jsp").forward(request, response);

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String email = request.getUserPrincipal().getName();
        String description = request.getParameter("description");

        Part filePart = request.getPart("profileImage");
        String fileName = null;

        UserDto currentUser = userBean.findByEmail(email);

        if (filePart != null && filePart.getSize() > 0) {
            // Luăm doar numele fișierului
            fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();

            // REPARAREA CĂII: Folosim folderul temporar al serverului sau o cale relativă curată
            String uploadPath = getServletContext().getRealPath("") + File.separator + "uploads";
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }

            // Salvarea propriu-zisă
            try {
                filePart.write(uploadPath + File.separator + fileName);
            } catch (IOException e) {
                // Dacă scrierea directă eșuează în GlassFish, folosim InputStream
                java.nio.file.Files.copy(
                        filePart.getInputStream(),
                        new File(uploadPath + File.separator + fileName).toPath(),
                        java.nio.file.StandardCopyOption.REPLACE_EXISTING
                );
            }
        } else if (currentUser != null) {
            fileName = currentUser.getCvFileName();
        }

        try {
            userBean.updateProfileDepartament(email, description, fileName, null, null, null, null);
            response.sendRedirect(request.getContextPath() + "/MyAccount?success=true");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/MyAccount?error=true");
        }
    }
}