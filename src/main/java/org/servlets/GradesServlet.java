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

            if (request.isUserInRole("STUDENT")) {
                response.sendError(HttpServletResponse.SC_FORBIDDEN, "Studentul nu poate modifica notele.");
                return;
            }
            if (!request.isUserInRole("COMPANIE") && !request.isUserInRole("DEPARTAMENT")) {
                response.sendError(HttpServletResponse.SC_FORBIDDEN, "Acces interzis.");
                return;
            }

            try {
                Long applicationId = Long.parseLong(request.getParameter("applicationId"));
                Integer nota = Integer.parseInt(request.getParameter("nota"));

                if (nota >= 1 && nota <= 10) {
                    jobBean.updateApplicantGrade(applicationId, nota);
                } else {
                    request.getSession().setAttribute("errorMessage", "Nota trebuie să fie între 1 și 10!");
                }
            } catch (NumberFormatException e) {
                request.getSession().setAttribute("errorMessage", "Date introduse incorect!");
            }

            response.sendRedirect(request.getContextPath() + "/GradesServlet");
        }
    }