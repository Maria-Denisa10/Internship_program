<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>

<t:pageTemplate pageTitle="Applicants">
    <div class="container mt-4">
        <div class="d-flex justify-content-between align-items-center mb-3">
            <h2>Aplicatii (grupate pe job)</h2>
        </div>

        <c:forEach var="block" items="${jobApplicants}">
            <div class="card shadow-sm mb-4">
                <div class="card-header d-flex justify-content-between align-items-center">
                    <div>
                        <strong>${block.job.numePozitie}</strong>
                        <div class="text-muted small">
                                ${block.job.firma} • ${block.job.perioada}
                        </div>
                    </div>
                    <span class="badge bg-primary">
                        Total: <c:out value="${block.applicants.size()}"/>
                    </span>
                </div>

                <div class="card-body p-0">
                    <c:choose>
                        <c:when test="${empty block.applicants}">
                            <div class="p-3 text-muted">Nu există aplicanți pentru acest job.</div>
                        </c:when>
                        <c:otherwise>
                            <div class="table-responsive">
                                <table class="table table-hover mb-0">
                                    <thead class="table-light">
                                    <tr>
                                        <th>Nume student</th>
                                        <th>Email</th>
                                        <th class="text-center">CV</th>
                                        <th class="text-center">Student Info</th>
                                    </tr>
                                    </thead>
                                    <tbody>
                                    <c:forEach var="a" items="${block.applicants}">
                                        <tr>
                                            <td>
                                                    <%-- FIXED: Changed a.id back to a.applicationId --%>
                                                <a href="${pageContext.request.contextPath}/StudentInfoServlet?applicationId=${a.applicationId}">
                                                        ${a.numeStudent}
                                                </a>
                                            </td>
                                            <td>${a.emailStudent}</td>
                                            <td class="text-center">
                                                <c:choose>
                                                    <c:when test="${not empty a.cvFileName}">
                                                        <a target="_blank" class="btn btn-sm btn-info text-white"
                                                           href="${pageContext.request.contextPath}/FileDownloadServlet?fileName=${a.cvFileName}">
                                                            <i class="fas fa-file-pdf"></i> Deschide CV
                                                        </a>
                                                    </c:when>
                                                    <c:otherwise>
                                                        <span class="text-muted small">-</span>
                                                    </c:otherwise>
                                                </c:choose>
                                            </td>
                                            <td class="text-center">
                                                    <%-- FIXED: Changed a.id back to a.applicationId --%>
                                                <a class="btn btn-sm btn-outline-primary"
                                                   href="${pageContext.request.contextPath}/StudentInfoServlet?applicationId=${a.applicationId}">
                                                    <i class="fas fa-eye"></i> View
                                                </a>
                                            </td>
                                        </tr>
                                    </c:forEach>
                                    </tbody>
                                </table>
                            </div>
                        </c:otherwise>
                    </c:choose>
                </div>
            </div>
        </c:forEach>
    </div>
</t:pageTemplate>