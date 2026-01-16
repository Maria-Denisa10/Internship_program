<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@ page import="java.time.LocalDate" %>

<t:pageTemplate pageTitle="Note Practica">
    <div class="container mt-4">

        <div class="d-flex justify-content-between align-items-center mb-4">
            <h2 class="fw-bold text-dark">
                <i class="fas fa-graduation-cap me-2 text-primary"></i>
                Catalog Note Practica
            </h2>

            <c:if test="${pageContext.request.isUserInRole('COMPANIE') || pageContext.request.isUserInRole('DEPARTAMENT')}">
                <a href="${pageContext.request.contextPath}/ExportExcelServlet" class="btn btn-outline-success shadow-sm">
                    <i class="fas fa-file-excel me-2"></i>Descarca Catalog (Excel)
                </a>
            </c:if>
        </div>

        <c:if test="${not empty sessionScope.errorMessage}">
            <div class="alert alert-danger">
                    ${sessionScope.errorMessage}
            </div>
            <c:remove var="errorMessage" scope="session" />
        </c:if>

        <div class="card shadow border-0 rounded-3">
            <div class="card-body p-0">
                <div class="table-responsive">
                    <table class="table table-hover align-middle mb-0">
                        <thead class="table-dark">
                        <tr>
                            <th class="ps-4 py-3">Student</th>
                            <th>Post Practica</th>
                            <th class="text-center">Nota Actuala</th>
                            <th class="text-end pe-4">Actiune</th>
                        </tr>
                        </thead>

                        <tbody>
                        <c:set var="hasStudents" value="false" />

                        <c:forEach var="block" items="${jobApplicants}">
                            <c:forEach var="a" items="${block.applicants}">
                                <c:if test="${a.status == 'ACCEPTED'}">
                                    <c:set var="hasStudents" value="true" />

                                    <tr>
                                        <td class="ps-4">
                                            <div class="fw-bold text-dark">${a.numeStudent}</div>
                                            <div class="small text-muted">${a.emailStudent}</div>
                                        </td>

                                        <td>
                                            <span class="badge bg-info text-dark bg-opacity-10 border border-info border-opacity-25 px-3 py-2">
                                                <i class="fas fa-briefcase me-1"></i> ${block.job.numePozitie}
                                            </span>
                                        </td>

                                        <td class="text-center">
                                            <c:choose>
                                                <c:when test="${not empty a.nota}">
                                                    <span class="fw-bold fs-5 ${a.nota >= 5 ? 'text-success' : 'text-danger'}">${a.nota}</span>
                                                </c:when>
                                                <c:otherwise>
                                                    <span class="text-muted fst-italic small">Nenotat</span>
                                                </c:otherwise>
                                            </c:choose>
                                        </td>

                                        <td class="text-end pe-4">
                                            <c:choose>


                                                <c:when test="${pageContext.request.isUserInRole('STUDENT')}">
                                                    <span class="text-muted small">Doar vizualizare</span>
                                                </c:when>


                                                <c:otherwise>
                                                    <c:choose>
                                                        <c:when test="${pageContext.request.isUserInRole('DEPARTAMENT') && block.job.firma != 'DEPARTAMENT'}">
                                                            <span class="badge bg-secondary bg-opacity-10 text-secondary border border-secondary border-opacity-25 px-3 py-2">
                                                                <i class="fas fa-lock me-1"></i> Notare rezervata companiei
                                                            </span>
                                                        </c:when>

                                                        <%-- Altfel (e Companie sau e Departament pentru job intern), afișăm formularul --%>
                                                        <c:otherwise>
                                                            <form action="${pageContext.request.contextPath}/GradesServlet"
                                                                  method="POST"
                                                                  class="d-flex justify-content-end align-items-center">

                                                                <input type="hidden" name="applicationId" value="${a.applicationId}">

                                                                <div class="d-flex align-items-center">
                                                                    <div class="me-2" style="width: 75px;">
                                                                        <input type="number"
                                                                               name="nota"
                                                                               value="${a.nota}"
                                                                               min="1" max="10"
                                                                               class="form-control form-control-sm text-center fw-bold border-primary"
                                                                               placeholder="1-10"
                                                                               required>
                                                                    </div>

                                                                    <button type="submit"
                                                                            class="btn btn-sm btn-success shadow-sm d-flex align-items-center px-3">
                                                                        <i class="fas fa-check-circle me-1"></i> Posteaza Nota
                                                                    </button>
                                                                </div>
                                                            </form>
                                                        </c:otherwise>
                                                    </c:choose>
                                                </c:otherwise>

                                            </c:choose>
                                        </td>
                                    </tr>

                                </c:if>
                            </c:forEach>
                        </c:forEach>

                        <c:if test="${not hasStudents}">
                            <tr>
                                <td colspan="4" class="text-center py-5 text-muted">
                                    <i class="fas fa-user-slash fa-2x mb-3 d-block"></i>
                                    Nu exista studenti acceptati pentru a fi notati.
                                </td>
                            </tr>
                        </c:if>

                        </tbody>
                    </table>
                </div>
            </div>
        </div>

        <div class="mt-3 text-muted small">
            <i class="fas fa-info-circle me-1 text-info"></i>
            Notele pot fi modificate doar pana la data de finalizare a fiecarui stagiu de practica.
        </div>

    </div>
</t:pageTemplate>
