<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>

<t:pageTemplate pageTitle="Dashboard Practica ULBS">
    <div class="container mt-4">
        <c:if test="${param.error == 'already_applied'}">
            <div class="alert alert-warning">
                You already applied for this job. Please wait for a response.
            </div>
        </c:if>
        <div class="d-flex justify-content-between align-items-center mb-4">
            <h2>Posturi pentru practica</h2>

            <div class="d-flex gap-2">
                <c:if test="${pageContext.request.isUserInRole('COMPANIE')}">
                    <a href="${pageContext.request.contextPath}/ApplicantsServlet"
                       class="btn btn-outline-dark">
                        View Applicants
                    </a>
                </c:if>

                <c:if test="${pageContext.request.isUserInRole('COMPANIE') || pageContext.request.isUserInRole('DEPARTAMENT')}">
                    <button type="button" class="btn btn-warning"
                            data-bs-toggle="modal" data-bs-target="#createJobModal">
                        <i class="fas fa-plus-circle"></i> Create Job
                    </button>
                </c:if>
            </div>
        </div>


        <div class="row">
            <c:forEach var="job" items="${jobs}">
                <div class="col-md-4 mb-3">
                    <div class="card shadow-sm border-primary h-100">
                        <div class="card-header bg-primary text-white">
                            <h5 class="mb-0">${job.numePozitie}</h5>
                        </div>
                        <div class="card-body">
                            <p><strong>Firma:</strong> ${job.firma}</p>
                            <p><strong>Perioada:</strong> ${job.perioada}</p>
                            <p>${job.descriere}</p>
                            <span class="badge bg-secondary">Locuri: ${job.numarLocuri}</span>
                        </div>


                        <div class="card-footer bg-transparent border-top-0">
                                <%-- Studenții pot aplica --%>
                                    <c:if test="${pageContext.request.isUserInRole('STUDENT')}">

                                        <c:set var="alreadyApplied" value="${appliedMap[job.id]}" />
                                        <c:if test="${!alreadyApplied}">
                                            <a href="${pageContext.request.contextPath}/ApplyServlet?jobId=${job.id}"
                                               class="btn btn-outline-primary w-100 mb-2">
                                                Apply Now
                                            </a>
                                        </c:if>

                                        <c:if test="${alreadyApplied}">
                                            <button class="btn btn-secondary w-100 mb-2" disabled>
                                                Already applied (pending)
                                            </button>
                                        </c:if>

                                    </c:if>
                        </div>
                    </div>
                </div>
            </c:forEach>
        </div>
    </div>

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
    <div class="row">
        <div class="col-md-8">
        </div>
    </div>
</t:pageTemplate>