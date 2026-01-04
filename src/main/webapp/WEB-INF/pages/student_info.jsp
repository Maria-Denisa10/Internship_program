<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<t:pageTemplate pageTitle="Detalii Aplicant">
    <div class="container mt-4">
        <div class="card shadow">
            <div class="card-header bg-primary text-white">
                <h3 class="mb-0">Profil Aplicant: ${student.numeStudent}</h3>
            </div>
            <div class="card-body">
                <p><strong>Email:</strong> ${student.emailStudent}</p>
                <p><strong>Job Aplicat:</strong> ${student.jobName}</p>
                <p><strong>Mesaj:</strong></p>
                <div class="p-3 bg-light border rounded">
                        ${student.mesaj}
                </div>
                <hr>
                <a href="${pageContext.request.contextPath}/ApplicantsServlet" class="btn btn-secondary">Inapoi la lista</a>
            </div>
        </div>
    </div>
</t:pageTemplate>