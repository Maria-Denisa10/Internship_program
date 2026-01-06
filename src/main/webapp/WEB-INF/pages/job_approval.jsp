<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<t:pageTemplate pageTitle="Aprobare Joburi">
    <div class="container mt-4">
        <h2>Gestionare Posturi Practica</h2>
        <table class="table table-bordered mt-3 shadow-sm">
            <thead class="table-dark">
            <tr>
                <th>Pozitie</th>
                <th>Firma</th>
                <th>Status Curent</th>
                <th>Actiuni</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="job" items="${jobs}">
                <tr>
                    <td>${job.numePozitie}</td>
                    <td>${job.firma}</td>
                    <td>
                            <span class="badge ${job.status == 'ACCEPTED' ? 'bg-success' : (job.status == 'REJECTED' ? 'bg-danger' : 'bg-warning')}">
                                    ${job.status}
                            </span>
                    </td>
                    <td>
                        <form action="${pageContext.request.contextPath}/JobApprovalServlet" method="POST" style="display:inline;">
                            <input type="hidden" name="jobId" value="${job.id}">
                            <button type="submit" name="action" value="ACCEPT" class="btn btn-sm btn-success">Accept</button>
                            <button type="submit" name="action" value="REJECT" class="btn btn-sm btn-danger">Reject</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </div>
</t:pageTemplate>
