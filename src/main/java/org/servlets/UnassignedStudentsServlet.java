package org.servlets;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.HttpConstraint;
import jakarta.servlet.annotation.ServletSecurity;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import org.common.UserDto;
import org.ejb.UserBean;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@ServletSecurity(value = @HttpConstraint(rolesAllowed = {"DEPARTAMENT"}))
@WebServlet(name = "UnassignedStudentsServlet", value = "/UnassignedStudentsServlet")
public class UnassignedStudentsServlet extends HttpServlet {

    @EJB
    private UserBean userBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        List<UserDto> students = userBean.getUnassignedImportedStudents();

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
        String email = request.getParameter("email");
        String nume = request.getParameter("nume");

        if (email != null && nume != null) {
            userBean.assignToFaculty(email, nume);
        }

        // Redirecționăm înapoi la listă cu mesaj de succes
        response.sendRedirect(request.getContextPath() + "/UnassignedStudentsServlet?success=true");
    }
}