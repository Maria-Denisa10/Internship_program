<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>

<t:pageTemplate pageTitle="Aplica pentru ${job.numePozitie}">
    <div class="container mt-4">
        <h1 class="mb-4">Aplica pentru postul: ${job.numePozitie}</h1>

        <div class="row">
            <div class="col-md-4">
                <div class="card shadow-sm border-primary">
                    <div class="card-header bg-primary text-white">
                        <h5 class="mb-0">${job.numePozitie}</h5>
                    </div>
                    <div class="card-body">
                        <p><strong>Firma:</strong> ${job.firma}</p>
                        <p><strong>Perioada:</strong> ${job.perioada}</p>
                        <p><strong>Locuri disponibile:</strong> ${job.numarLocuri}</p>
                        <p>${job.descriere}</p>
                    </div>
                </div>
            </div>

            <div class="col-md-8">
                <form action="${pageContext.request.contextPath}/ApplyServlet" method="POST" enctype="multipart/form-data">
                    <input type="hidden" name="jobId" value="${job.id}">

                    <h5 class="mb-3">Date personale</h5>
                    <div class="mb-3">
                        <label class="form-label">Nume complet</label>
                        <input type="text" name="numeStudent" class="form-control" required>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Email</label>
                        <input type="email" name="emailStudent" class="form-control" value="${pageContext.request.userPrincipal.name}" readonly>
                    </div>

                    <h5 class="mt-4 mb-3">Documente</h5>
                    <div class="mb-3">
                        <label class="form-label">Incarca CV (PDF)</label>
                        <input type="file" name="cv" class="form-control" accept="application/pdf" required>
                        <div class="form-text">Te rugam sa incarci doar fisiere in format PDF.</div>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Mesaj suplimentar</label>
                        <textarea name="mesaj" class="form-control" rows="3" placeholder="Scrie un scurt mesaj angajatorului..."></textarea>
                    </div>

                    <div class="text-center mt-4">
                        <button type="submit" class="btn btn-primary btn-lg px-5">Aplica</button>
                    </div>
                </form>
            </div>
        </div>
    </div>
</t:pageTemplate>