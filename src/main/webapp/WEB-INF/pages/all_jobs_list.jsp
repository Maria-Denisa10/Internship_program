<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>

<t:pageTemplate pageTitle="Registru Complet Joburi">
    <div class="container mt-4">
        <div class="d-flex justify-content-between mb-4">
            <h2>Registru Complet Joburi</h2>

                <%-- Butonul de creare rămâne disponibil pentru rolurile cu permisiuni --%>
            <c:if test="${pageContext.request.isUserInRole('COMPANIE') || pageContext.request.isUserInRole('DEPARTAMENT')}">
                <button type="button" class="btn btn-warning" data-bs-toggle="modal" data-bs-target="#createJobModal">
                    <i class="fas fa-plus-circle"></i> Create Job Practica
                </button>
            </c:if>
        </div>

        <div class="row">
            <c:forEach var="job" items="${jobs}">
                <div class="col-md-4 mb-3">
                        <%-- Design uniform: toate cardurile au bordură albastră --%>
                    <div class="card shadow-sm border-primary h-100">

                        <div class="card-header bg-primary text-white">
                            <h5 class="mb-0">${job.numePozitie}</h5>
                        </div>

                        <div class="card-body">
                            <p><strong>Firma:</strong> ${job.firma}</p>
                            <p><strong>Perioada:</strong> ${job.perioada}</p>
                            <p><strong>Domeniu:</strong> ${job.domeniu}</p>
                            <p>${job.descriere}</p>
                            <span class="badge bg-secondary">Locuri: ${job.numarLocuri}</span>
                        </div>

                        <div class="card-footer bg-transparent border-top-0">
                                <%-- Acțiune specifică pentru Companie --%>
                            <c:if test="${pageContext.request.isUserInRole('COMPANIE')}">
                                <a href="${pageContext.request.contextPath}/ApplicantsServlet?jobId=${job.id}"
                                   class="btn btn-outline-dark w-100">
                                    <i class="fas fa-users"></i> View Applicants
                                </a>
                            </c:if>

                                <%-- Acțiune vizibilă pentru Departament --%>
                            <c:if test="${pageContext.request.isUserInRole('DEPARTAMENT')}">
                                <span class="text-muted small">Vizualizare mod administrator</span>
                            </c:if>
                        </div>
                    </div>
                </div>
            </c:forEach>
        </div>
    </div>

    <%-- Modalul pentru adăugare job --%>
    <div class="modal fade" id="createJobModal" tabindex="-1">
        <div class="modal-dialog">
            <div class="modal-content">
                <form action="${pageContext.request.contextPath}/JobServlet" method="POST">
                    <div class="modal-header">
                        <h5 class="modal-title">Adauga Job Practica</h5>
                        <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                    </div>
                    <div class="modal-body">
                        <input type="text" name="domeniu" class="form-control mb-2" placeholder="Domeniu" required>
                        <input type="text" name="firma" class="form-control mb-2" placeholder="Firma" required>
                        <input type="text" name="perioada" class="form-control mb-2" placeholder="Perioada" required>
                        <input type="text" name="numePozitie" class="form-control mb-2" placeholder="Nume Pozitie" required>
                        <textarea name="descriere" class="form-control mb-2" placeholder="Descriere"></textarea>
                        <input type="number" name="numarLocuri" class="form-control mb-2" placeholder="Numar Pozitii" required>
                    </div>
                    <div class="modal-footer">
                        <button type="submit" class="btn btn-primary">Create</button>
                    </div>
                </form>
            </div>
        </div>
    </div>
</t:pageTemplate>