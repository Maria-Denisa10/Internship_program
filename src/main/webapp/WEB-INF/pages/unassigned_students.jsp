<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>

<t:pageTemplate pageTitle="Evidenta Studenti Fara Job">

    <div class="container mt-4">
        <div class="row">

            <!-- STÂNGA: STUDENȚI -->
            <div class="col-lg-6">
                <div class="card shadow">
                    <div class="card-header bg-danger text-white">
                        <h5 class="mb-0">Studenti fara job</h5>
                    </div>

                    <div class="card-body">
                        <form action="${pageContext.request.contextPath}/UnassignedStudentsServlet" method="POST">

                            <c:if test="${empty unassignedStudents}">
                                <div class="text-muted text-center py-4">
                                    Nu exista studenti nerepartizati.
                                </div>
                            </c:if>

                            <c:if test="${not empty unassignedStudents}">
                                <div class="table-responsive">
                                    <table class="table table-striped align-middle">
                                        <thead>
                                        <tr>
                                            <th style="width:40px;"></th>
                                            <th>Nume</th>
                                            <th>Email</th>
                                        </tr>
                                        </thead>
                                        <tbody>
                                        <c:forEach var="s" items="${unassignedStudents}">
                                            <tr>
                                                <td class="text-center">
                                                    <input type="checkbox"
                                                           name="selectedEmails"
                                                           value="${s.email}">
                                                </td>
                                                <td>${s.username}</td>
                                                <td>${s.email}</td>
                                            </tr>
                                        </c:forEach>
                                        </tbody>
                                    </table>
                                </div>
                            </c:if>

                            <!-- DREAPTA: JOBURI DEPARTAMENT -->
                            <div class="card mt-4 shadow-sm">
                                <div class="card-header bg-dark text-white">
                                    <h6 class="mb-0">Joburi Departament</h6>
                                </div>
                                <div class="card-body">

                                    <c:if test="${empty departamentJobs}">
                                        <div class="text-muted text-center py-3">
                                            Nu exista joburi cu firma = "DEPARTAMENT".
                                        </div>
                                    </c:if>

                                    <c:if test="${not empty departamentJobs}">
                                        <select name="jobId" class="form-select" required>
                                            <option value="" disabled selected>Alege un job...</option>
                                            <c:forEach var="j" items="${departamentJobs}">
                                                <option value="${j.id}">
                                                        ${j.numePozitie} | Domeniu: ${j.domeniu} | Perioada: ${j.perioada}
                                                </option>
                                            </c:forEach>
                                        </select>
                                    </c:if>

                                    <div class="d-grid mt-3">
                                        <button type="submit" class="btn btn-success">
                                            Aloca studentii selectati
                                        </button>
                                    </div>

                                </div>
                            </div>

                        </form>
                    </div>
                </div>
            </div>

            <!-- DREAPTA: (opțional) poți pune aici o previzualizare / listă repartizări -->
            <div class="col-lg-6">
                <div class="card shadow">
                    <div class="card-header bg-primary text-white">
                        <h5 class="mb-0">Info</h5>
                    </div>



                    <div class="card-body text-muted">
                        Selecteaza studenti din stanga, alege un job de departament, apoi apasa, Aloca.
                        Se vor introduce in tabela <strong>repartizari_departament</strong>.
                    </div>
                </div>
            </div>
            <div class="d-flex justify-content-between align-items-center mb-3">
                <h3>Studenti Nealocati</h3>
                <a href="${pageContext.request.contextPath}/UnassignedStudentsServlet?action=export"
                   class="btn btn-outline-success shadow-sm">
                    <i class="fas fa-file-export me-1"></i> Exporta Studenti fara practica
                </a>
            </div>

        </div>
    </div>

</t:pageTemplate>
