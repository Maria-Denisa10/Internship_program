package org.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

@WebServlet(name = "FileDownloadServlet", value = "/FileDownloadServlet")
public class FileDownloadServlet extends HttpServlet {


    private static final String BASE_PATH = "C:/uploads/";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String fileName = request.getParameter("fileName");

        if (fileName == null || fileName.trim().isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing file name.");
            return;
        }

        String decodedFileName = URLDecoder.decode(fileName, StandardCharsets.UTF_8);

        String cleanFileName = decodedFileName.contains("/")
                ? decodedFileName.substring(decodedFileName.lastIndexOf("/") + 1)
                : decodedFileName;

        File file = new File(BASE_PATH, cleanFileName);

        if (file.exists() && !file.isDirectory()) {
            response.setContentType("application/pdf");

            response.setHeader("Content-Disposition", "inline; filename=\"" + file.getName() + "\"");
            response.setContentLength((int) file.length());

            try (FileInputStream in = new FileInputStream(file);
                 OutputStream out = response.getOutputStream()) {

                byte[] buffer = new byte[8192]; // 8KB buffer
                int bytesRead;
                while ((bytesRead = in.read(buffer)) != -1) {
                    out.write(buffer, 0, bytesRead);
                }
                out.flush();
            }
        } else {
            response.sendError(HttpServletResponse.SC_NOT_FOUND,
                    "File not found at: " + file.getAbsolutePath());
        }
    }
}