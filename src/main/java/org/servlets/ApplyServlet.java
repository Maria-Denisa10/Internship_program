package org.servlets;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import org.common.JobDto;
import org.ejb.JobBean;

import java.io.File;
import java.io.IOException;

@WebServlet(name = "ApplyServlet", value = "/ApplyServlet")
@MultipartConfig
public class ApplyServlet extends HttpServlet {

    @EJB
    private JobBean jobBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Aceasta parte doar afiseaza pagina de aplicare
        String jobIdStr = request.getParameter("jobId");
        if (jobIdStr != null) {
            Long jobId = Long.parseLong(jobIdStr);
            JobDto job = jobBean.findById(jobId);
            request.setAttribute("job", job);
        }
        request.getRequestDispatcher("/WEB-INF/pages/apply.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            Long jobId = Long.parseLong(request.getParameter("jobId"));
            String numeStudent = request.getParameter("numeStudent");
            String emailStudent = request.getParameter("emailStudent");
            String mesaj = request.getParameter("mesaj");
// === BLOCK MULTIPLE APPLICATIONS ===
            if (jobBean.hasPendingApplication(jobId, emailStudent)) {
                response.sendRedirect(request.getContextPath() + "/JobServlet?error=already_applied");
                return;
            }
            Part filePart = request.getPart("cv");

            String fileName = System.currentTimeMillis() + "_cv.pdf";

            String uploadPath = "C:/uploads/";
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }

            File file = new File(uploadPath, fileName);
            try (java.io.InputStream input = filePart.getInputStream()) {
                java.nio.file.Files.copy(input, file.toPath(), java.nio.file.StandardCopyOption.REPLACE_EXISTING);
            }

            String dbPath = "uploads/" + fileName;

            if (jobBean != null) {
                jobBean.createApplication(jobId, numeStudent, emailStudent, dbPath, mesaj);
            } else {
                System.out.println("EROARE: jobBean este NULL!");
            }

            response.sendRedirect(request.getContextPath() + "/JobServlet?success=true");

        } catch (Exception e) {

            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/JobServlet?error=db_failed");
        }
    }
}