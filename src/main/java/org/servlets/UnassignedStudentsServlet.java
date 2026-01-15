package org.servlets;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.HttpConstraint;
import jakarta.servlet.annotation.ServletSecurity;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import org.common.JobDto;
import org.common.UserDto;
import org.ejb.JobBean;
import org.ejb.UserBean;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@ServletSecurity(value = @HttpConstraint(rolesAllowed = {"DEPARTAMENT"}))
@WebServlet(name = "UnassignedStudentsServlet", value = "/UnassignedStudentsServlet")
public class UnassignedStudentsServlet extends HttpServlet {

    @EJB
    private UserBean userBean;
    @EJB
    private JobBean jobBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        List<UserDto> students = userBean.getUnassignedStudentsFromGroups();
        request.setAttribute("unassignedStudents", students);


        request.setAttribute("departamentJobs", jobBean.getDepartamentJobs());

        if ("export".equals(action)) {
            response.setContentType("text/csv; charset=UTF-8");
            response.setHeader("Content-Disposition", "attachment; filename=studenti_fara_practica.csv");

            try (PrintWriter writer = response.getWriter()) {
                writer.println("sep=;");

                writer.write('\ufeff');

                writer.println("Nume Student;Adresa Email");


                for (UserDto s : students) {

                    String nume = (s.getUsername() != null) ? s.getUsername() : "";
                    String email = (s.getEmail() != null) ? s.getEmail() : "";
                    writer.println(nume + ";" + email);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return;
        }

        request.setAttribute("unassignedStudents", students);
        request.getRequestDispatcher("/WEB-INF/pages/unassigned_students.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String[] selectedEmails = request.getParameterValues("selectedEmails");
        String jobIdStr = request.getParameter("jobId");

        if (selectedEmails == null || selectedEmails.length == 0 || jobIdStr == null || jobIdStr.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/UnassignedStudentsServlet?error=select");
            return;
        }

        Long jobId = Long.parseLong(jobIdStr);

        for (String email : selectedEmails) {
            userBean.assignStudentToDepartamentJob(email, jobId);
        }

        response.sendRedirect(request.getContextPath() + "/UnassignedStudentsServlet?success=true");
    }


}