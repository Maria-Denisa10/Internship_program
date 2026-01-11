package org.servlets;

import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import org.ejb.ProfileImageBean;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

@WebServlet(name = "ProfileImageServlet", value = "/ProfileImageServlet")
@MultipartConfig(
        fileSizeThreshold = 1024 * 1024, // 1MB
        maxFileSize = 1024 * 1024 * 5,    // 5MB
        maxRequestSize = 1024 * 1024 * 10 // 10MB
)
public class ProfileImageServlet extends HttpServlet {

    @Inject
    ProfileImageBean profileImageBean;

    // păstrează același stil ca proiectul (C:/uploads/)
    private static final String UPLOAD_BASE_PATH = "C:/uploads/profile_images/";

    // fallback image din proiect (deja există)
    private static final String DEFAULT_IMAGE_PATH = "/resources/img/ulbs_logo.png";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String userEmail = request.getUserPrincipal().getName();

        String fileName = profileImageBean.getFileNameByEmail(userEmail);
        String storedContentType = profileImageBean.getContentTypeByEmail(userEmail);

        if (fileName == null || fileName.trim().isEmpty()) {
            // returnează imagine default din webapp
            try (InputStream in = request.getServletContext().getResourceAsStream(DEFAULT_IMAGE_PATH)) {
                if (in == null) {
                    response.sendError(HttpServletResponse.SC_NOT_FOUND, "Default image not found.");
                    return;
                }
                response.setContentType("image/png"); // ulbs_logo.png
                copyStream(in, response.getOutputStream());
            }
            return;
        }

        File file = new File(UPLOAD_BASE_PATH, fileName);
        if (!file.exists() || file.isDirectory()) {
            // dacă DB are referință dar fișierul lipsește -> fallback
            try (InputStream in = request.getServletContext().getResourceAsStream(DEFAULT_IMAGE_PATH)) {
                if (in == null) {
                    response.sendError(HttpServletResponse.SC_NOT_FOUND, "Profile image not found.");
                    return;
                }
                response.setContentType("image/png");
                copyStream(in, response.getOutputStream());
            }
            return;
        }

        String contentType = storedContentType;
        if (contentType == null || contentType.trim().isEmpty()) {
            contentType = Files.probeContentType(file.toPath());
        }
        if (contentType == null) {
            contentType = "application/octet-stream";
        }

        response.setContentType(contentType);
        response.setHeader("Cache-Control", "no-store, no-cache, must-revalidate, max-age=0");

        try (InputStream in = new FileInputStream(file);
             OutputStream out = response.getOutputStream()) {
            copyStream(in, out);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String userEmail = request.getUserPrincipal().getName();

        Part imagePart = request.getPart("profileImage");
        if (imagePart == null || imagePart.getSize() <= 0) {
            response.sendRedirect(request.getContextPath() + "/AccountServlet?success=false");
            return;
        }

        String contentType = imagePart.getContentType();
        if (!isAllowedImageContentType(contentType)) {
            response.sendRedirect(request.getContextPath() + "/AccountServlet?success=false&img=type");
            return;
        }

        // extensie pe baza contentType
        String extension = extensionForContentType(contentType);
        String safeEmail = userEmail.replaceAll("[^a-zA-Z0-9]", "_");
        String fileName = safeEmail + "_PROFILE" + extension;

        File uploadDir = new File(UPLOAD_BASE_PATH);
        if (!uploadDir.exists()) {
            uploadDir.mkdirs();
        }

        File fileToSave = new File(uploadDir, fileName);

        try (InputStream input = imagePart.getInputStream()) {
            Files.copy(input, fileToSave.toPath(), StandardCopyOption.REPLACE_EXISTING);
        }

        // persistă referința în DB
        profileImageBean.upsertProfileImage(userEmail, fileName, contentType);

        response.sendRedirect(request.getContextPath() + "/AccountServlet?success=true");
    }

    private static boolean isAllowedImageContentType(String contentType) {
        if (contentType == null) return false;
        return contentType.equalsIgnoreCase("image/jpeg")
                || contentType.equalsIgnoreCase("image/jpg")
                || contentType.equalsIgnoreCase("image/png")
                || contentType.equalsIgnoreCase("image/webp");
    }

    private static String extensionForContentType(String contentType) {
        if (contentType == null) return ".img";
        switch (contentType.toLowerCase()) {
            case "image/jpeg":
            case "image/jpg":
                return ".jpg";
            case "image/png":
                return ".png";
            case "image/webp":
                return ".webp";
            default:
                return ".img";
        }
    }

    private static void copyStream(InputStream in, OutputStream out) throws IOException {
        byte[] buffer = new byte[8192];
        int read;
        while ((read = in.read(buffer)) != -1) {
            out.write(buffer, 0, read);
        }
        out.flush();
    }
}
