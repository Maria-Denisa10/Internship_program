    package org.servlets;

    import jakarta.ejb.EJB;
    import jakarta.servlet.ServletException;
    import jakarta.servlet.annotation.HttpConstraint;
    import jakarta.servlet.annotation.ServletSecurity;
    import jakarta.servlet.annotation.WebServlet;
    import jakarta.servlet.http.HttpServlet;
    import jakarta.servlet.http.HttpServletRequest;
    import jakarta.servlet.http.HttpServletResponse;
    import org.ejb.JobBean;
    import org.common.JobApplicantsDto;

    import java.io.IOException;
    import java.util.List;


    @WebServlet(name = "GradesServlet", value = "/GradesServlet")
    public class GradesServlet extends HttpServlet {

        @EJB
        private JobBean jobBean;

        @Override
        protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
            List<JobApplicantsDto> jobApplicants = jobBean.findApplicantsGroupedByJob();

            request.setAttribute("jobApplicants", jobApplicants);

            request.getRequestDispatcher("/WEB-INF/pages/grades.jsp").forward(request, response);
        }

        @Override
        protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

            // 1. Păstrăm verificările de securitate ale colegului tău
            if (request.isUserInRole("STUDENT")) {
                response.sendError(HttpServletResponse.SC_FORBIDDEN, "Studentul nu poate modifica notele.");
                return;
            }

            if (!request.isUserInRole("COMPANIE") && !request.isUserInRole("DEPARTAMENT")) {
                response.sendError(HttpServletResponse.SC_FORBIDDEN, "Acces interzis.");
                return;
            }

            try {
                // 2. Preluăm datele din formular
                Long applicationId = Long.parseLong(request.getParameter("applicationId"));
                Integer nota = Integer.parseInt(request.getParameter("nota"));

                // 3. Identificăm firma care a postat jobul
                String numeFirma = jobBean.getCompanyNameByApplicationId(applicationId);

                boolean permisuneSalvare = false;

                // 4. Aplicăm restricția cerută de tine, păstrând contextul colegului
                if (request.isUserInRole("DEPARTAMENT")) {
                    // Dacă ești de la DEPARTAMENT, poți nota doar dacă jobul e intern
                    if ("DEPARTAMENT".equalsIgnoreCase(numeFirma)) {
                        permisuneSalvare = true;
                    } else {
                        request.getSession().setAttribute("errorMessage", "Departamentul poate nota doar studenții de la practica internă!");
                    }
                } else if (request.isUserInRole("COMPANIE")) {
                    // Dacă ești COMPANIE, presupunem că poți nota (colegul tău a lăsat accesul liber aici)
                    permisuneSalvare = true;
                }

                // 5. Executăm salvarea doar dacă s-a trecut de validarea firmei
                if (permisuneSalvare) {
                    if (nota >= 1 && nota <= 10) {
                        jobBean.updateApplicantGrade(applicationId, nota);
                        request.getSession().setAttribute("successMessage", "Nota a fost salvată cu succes!");
                    } else {
                        request.getSession().setAttribute("errorMessage", "Nota trebuie să fie între 1 și 10!");
                    }
                }

            } catch (NumberFormatException e) {
                request.getSession().setAttribute("errorMessage", "Date introduse incorect!");
            } catch (Exception e) {
                request.getSession().setAttribute("errorMessage", "Eroare la server: " + e.getMessage());
            }

            // 6. Redirecționarea originală
            response.sendRedirect(request.getContextPath() + "/GradesServlet");
        }
    }