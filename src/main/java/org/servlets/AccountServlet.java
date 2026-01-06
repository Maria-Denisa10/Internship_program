package org.servlets;

import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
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
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;


@WebServlet(name = "AccountServlet", value = "/AccountServlet")
@MultipartConfig(
        fileSizeThreshold = 1024 * 1024, // 1MB
        maxFileSize = 1024 * 1024 * 5,    // 5MB
        maxRequestSize = 1024 * 1024 * 10) // 10MB
public class AccountServlet extends HttpServlet {

    @Inject
    UserBean userBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getUserPrincipal().getName();
        UserDto user = userBean.findByUsername(username);
        request.setAttribute("user", user);





  /*  @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {


        String username = request.getUserPrincipal().getName();


        UserDto user = userBean.findByUsername(username);


        request.setAttribute("user", user);


      /*  if (request.isUserInRole("ADMIN")) {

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


    */

        request.getRequestDispatcher("/WEB-INF/pages/account.jsp")
                .forward(request, response);
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getUserPrincipal().getName();
        String description = request.getParameter("description");

        String m1 = request.getParameter("medieAn1");
        String m2 = request.getParameter("medieAn2");
        String m3 = request.getParameter("medieAn3");
        String m4 = request.getParameter("medieAn4");

        Part filePart = request.getPart("cvFile");
        String fileName = null;

        if (filePart != null && filePart.getSize() > 0) {
            fileName = username + "_CV.pdf";

            String uploadPath = getServletContext().getRealPath("") + File.separator + "uploads";
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }

            java.nio.file.Path destinationPath = Paths.get(uploadPath, fileName);
            try (InputStream input = filePart.getInputStream()) {
                Files.copy(input, destinationPath, StandardCopyOption.REPLACE_EXISTING);
                System.out.println("DEBUG: Fisier salvat cu succes la: " + destinationPath);
            } catch (Exception e) {
                e.printStackTrace();
                System.out.println("ERROR: Nu s-a putut salva fisierul: " + e.getMessage());
            }
        }
         userBean.updateProfile(username, description, fileName, m1, m2, m3, m4);
        response.sendRedirect(request.getContextPath() + "/AccountServlet?success=true");
    }
}

