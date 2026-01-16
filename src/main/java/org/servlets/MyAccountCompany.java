package org.servlets;

import jakarta.annotation.security.DeclareRoles;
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
import org.common.UserDto;
import org.ejb.UserBean;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;

@DeclareRoles({ "COMPANIE" })
@ServletSecurity(value = @HttpConstraint(rolesAllowed = { "COMPANIE" }))
@WebServlet(name = "MyAccountCompanyServlet", value = "/MyAccountCompany")
@MultipartConfig(
        fileSizeThreshold = 1024 * 1024 * 1, // 1MB
        maxFileSize = 1024 * 1024 * 10,      // 10MB
        maxRequestSize = 1024 * 1024 * 15     // 15MB
)
public class MyAccountCompany extends HttpServlet {

    @EJB
    private UserBean userBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getUserPrincipal().getName();
        UserDto user = userBean.findByEmail(email);

        request.setAttribute("user", user);
        request.getRequestDispatcher("/WEB-INF/pages/MyAccount_company.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getUserPrincipal().getName();
        String description = request.getParameter("description");

        Part filePart = request.getPart("profileImage");
        String fileName = null;

        UserDto currentUser = userBean.findByEmail(email);

        if (filePart != null && filePart.getSize() > 0) {
            // acceptăm doar imagini
            String ct = filePart.getContentType();
            if (ct == null || !ct.toLowerCase().startsWith("image/")) {
                response.sendRedirect(request.getContextPath() + "/MyAccountCompany?invalidImage=true");
                return;
            }

            fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();

            // identic cu departamentul: upload în folderul aplicației /uploads
            String uploadPath = getServletContext().getRealPath("") + File.separator + "uploads";
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) uploadDir.mkdirs();

            try {
                filePart.write(uploadPath + File.separator + fileName);
            } catch (IOException e) {
                java.nio.file.Files.copy(
                        filePart.getInputStream(),
                        new File(uploadPath + File.separator + fileName).toPath(),
                        java.nio.file.StandardCopyOption.REPLACE_EXISTING
                );
            }

        } else if (currentUser != null) {
            // păstrăm poza existentă
            fileName = currentUser.getCvFileName();
        }

        try {
            // folosești aceeași metodă pe care o ai deja
            userBean.updateProfileDepartament(email, description, fileName, null, null, null, null);

            response.sendRedirect(request.getContextPath() + "/MyAccountCompany?success=true");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/MyAccountCompany?error=true");
        }
    }
}
