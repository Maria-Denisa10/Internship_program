package org.servlets;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.common.ApplicantDto;
import org.common.JobApplicantsDto;
import org.ejb.JobBean;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet(name = "ExportExcelServlet", value = "/ExportExcelServlet")
public class ExportExcelServlet extends HttpServlet {

    @EJB
    private JobBean jobBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/csv; charset=UTF-8");
        response.setHeader("Content-Disposition", "attachment; filename=catalog_practica.csv");

        try (PrintWriter writer = response.getWriter()) {
            writer.write('\ufeff');

            writer.println("Student;Email;Post Practica;Nota");

            List<JobApplicantsDto> data = jobBean.findApplicantsGroupedByJob();

            for (JobApplicantsDto block : data) {
                for (ApplicantDto a : block.getApplicants()) {
                    if ("ACCEPTED".equals(a.getStatus())) {
                        String nume = a.getNumeStudent();
                        String email = a.getEmailStudent();
                        String job = block.getJob().getNumePozitie();
                        String nota = (a.getNota() != null) ? a.getNota().toString() : "Nenotat";

                        writer.println(nume + ";" + email + ";" + job + ";" + nota);
                    }
                }
            }
        } catch (Exception e) {
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Eroare la generarea fisierului.");
        }
    }
}