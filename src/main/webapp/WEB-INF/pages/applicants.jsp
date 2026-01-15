<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>

<t:pageTemplate pageTitle="Gestionare Aplicanti">
    <div class="container-fluid mt-4 px-4">

        <c:if test="${not empty sessionScope.errorMessage}">
            <div class="alert alert-danger alert-dismissible fade show shadow-sm border-0 mb-4" role="alert">
                <i class="fas fa-exclamation-circle me-2"></i> ${sessionScope.errorMessage}
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                <c:remove var="errorMessage" scope="session" />
            </div>
        </c:if>

        <div class="row">
            <div class="col-lg-8">
                <h2 class="fw-bold mb-4 text-dark">Aplicatii primite</h2>

                <c:forEach var="block" items="${jobApplicants}">
                    <div class="card shadow-sm mb-5 border-0 rounded-3">
                        <div class="card-header bg-white py-3 border-bottom d-flex justify-content-between align-items-center">
                            <div>
                                <h4 class="text-primary fw-bold mb-0">${block.job.numePozitie}</h4>
                                <span class="text-muted small">Capacitate: <strong>${block.job.numarLocuri} locuri</strong></span>
                            </div>
                            <span class="badge bg-dark rounded-pill">Total: ${block.applicants.size()}</span>
                        </div>

                        <div class="table-responsive">
                            <table class="table table-hover align-middle mb-0">
                                <thead class="table-light">
                                <tr>
                                    <th class="ps-4">Candidat</th>
                                    <th class="text-center">Status</th>
                                    <th class="text-center">Document</th>
                                    <th class="text-end pe-4">Decizie</th>
                                </tr>
                                </thead>
                                <tbody>
                                <c:forEach var="a" items="${block.applicants}">
                                    <tr>
                                        <td class="ps-4">
                                            <div class="fw-bold">${a.numeStudent}</div>
                                            <div class="text-muted small">${a.emailStudent}</div>
                                        </td>
                                        <td class="text-center">
                                            <c:choose>
                                                <c:when test="${a.status == 'ACCEPTED'}">
                                                    <span class="badge bg-success rounded-pill px-3 py-2">Acceptat</span>
                                                </c:when>
                                                <c:when test="${a.status == 'REJECTED'}">
                                                    <span class="badge bg-danger rounded-pill px-3 py-2">Respins</span>
                                                </c:when>
                                                <c:otherwise>
                                                    <span class="badge bg-warning text-dark rounded-pill px-3 py-2">In asteptare</span>
                                                </c:otherwise>
                                            </c:choose>
                                        </td>
                                        <td class="text-center">
                                            <c:if test="${not empty a.cvFileName}">
                                                <a target="_blank" href="${pageContext.request.contextPath}/FileDownloadServlet?fileName=${a.cvFileName}"
                                                   class="btn btn-info btn-sm text-white px-3 rounded-pill shadow-sm">
                                                    <i class="fas fa-file-pdf me-1"></i> Vezi CV
                                                </a>
                                            </c:if>

                                        <td class="text-end pe-4">
                                                <%-- BUTON: Deschide formularul de trimitere mesaj --%>
                                            <button type="button" class="btn btn-outline-primary btn-sm px-3 rounded-pill me-2 shadow-sm"
                                                    data-bs-toggle="modal" data-bs-target="#messageModal${a.applicationId}">
                                                <i class="fas fa-comment-dots me-1"></i> Mesaj
                                            </button>

                                                    <c:if test="${a.status == 'PENDING' or empty a.status}">
                                                        <form action="${pageContext.request.contextPath}/ApplicantsServlet" method="POST" class="d-inline">
                                                            <input type="hidden" name="applicationId" value="${a.applicationId}">
                                                            <button type="submit" name="action" value="ACCEPT" class="btn btn-success btn-sm px-3 rounded-pill shadow-sm">Accept</button>
                                                            <button type="submit" name="action" value="REJECT" class="btn btn-outline-danger btn-sm px-3 rounded-pill">Reject</button>
                                                        </form>
                                                    </c:if>

                                            <div class="modal fade" id="messageModal${a.applicationId}" tabindex="-1" aria-hidden="true" style="text-align: left;">
                                                <div class="modal-dialog modal-dialog-centered">
                                                    <div class="modal-content border-0 shadow">
                                                        <div class="modal-header bg-primary text-white">
                                                            <h5 class="modal-title fw-bold"><i class="fas fa-paper-plane me-2"></i>Mesaj nou catre ${a.numeStudent}</h5>
                                                            <button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal"></button>
                                                        </div>
                                                        <form action="${pageContext.request.contextPath}/SendMessageServlet" method="POST">
                                                            <input type="hidden" name="sursa" value="applicants">
                                                            <div class="modal-body p-4">
                                                                    <%-- Date ascunse: Destinatarul este Studentul --%>
                                                                <input type="hidden" name="destinatarEmail" value="${a.emailStudent}">

                                                                <div class="mb-3">
                                                                    <label class="form-label fw-bold text-dark">Subiect</label>
                                                                    <input type="text" name="titlu" class="form-control" placeholder="Ex: Detalii interviu" required>
                                                                </div>
                                                                <div class="mb-3">
                                                                    <label class="form-label fw-bold text-dark">Mesaj</label>
                                                                    <textarea name="continut" class="form-control" rows="5" placeholder="Scrie mesajul tau..." required></textarea>
                                                                </div>
                                                            </div>
                                                            <div class="modal-footer bg-light">
                                                                <button type="button" class="btn btn-secondary rounded-pill" data-bs-dismiss="modal">Anuleaza</button>
                                                                <button type="submit" class="btn btn-primary rounded-pill px-4">Trimite Mesaj</button>
                                                            </div>
                                                        </form>
                                                    </div>
                                                </div>
                                            </div>
                                        </td>
                                </c:forEach>
                                </tbody>
                            </table>
                        </div>
                    </div>
                </c:forEach>
            </div>
            <div class="col-lg-4">
                <div class="card shadow-sm border-0 rounded-3 sticky-top" style="top: 20px;">
                    <div class="card-header bg-dark text-white py-3">
                        <h5 class="mb-0 fw-bold"><i class="fas fa-check-double text-success me-2"></i>Personal Selectat</h5>
                    </div>
                    <div class="card-body p-3">
                        <c:set var="totalAccepted" value="0" />
                        <c:forEach var="block" items="${jobApplicants}">

                            <c:set var="jobAcceptedCount" value="0" />
                            <c:forEach var="countCheck" items="${block.applicants}">
                                <c:if test="${countCheck.status == 'ACCEPTED'}">
                                    <c:set var="jobAcceptedCount" value="${jobAcceptedCount + 1}" />
                                </c:if>
                            </c:forEach>

                            <c:if test="${jobAcceptedCount > 0}">
                                <div class="mb-4">
                                    <div class="d-flex justify-content-between align-items-center mb-2 border-bottom pb-1">
                                        <span class="fw-bold text-primary text-uppercase small">${block.job.numePozitie}</span>
                                        <span class="badge bg-secondary-subtle text-dark rounded-pill small">${jobAcceptedCount}/${block.job.numarLocuri}</span>
                                    </div>

                                    <c:forEach var="a" items="${block.applicants}">
                                        <c:if test="${a.status == 'ACCEPTED'}">
                                            <c:set var="totalAccepted" value="${totalAccepted + 1}" />
                                            <div class="d-flex justify-content-between align-items-center bg-light p-3 mb-2 rounded-3 border">
                                                <div>
                                                    <div class="fw-bold text-dark">${a.numeStudent}</div>
                                                    <div class="text-muted small">${a.emailStudent}</div>
                                                </div>

                                                <form action="${pageContext.request.contextPath}/ApplicantsServlet" method="POST" class="m-0">
                                                    <input type="hidden" name="applicationId" value="${a.applicationId}">
                                                    <input type="hidden" name="action" value="REMOVE">
                                                    <button type="submit" class="btn btn-danger btn-sm px-2 py-1 shadow-sm" style="font-size: 0.75rem;">
                                                        <i class="fas fa-trash-alt me-1"></i> Sterge
                                                    </button>
                                                </form>
                                            </div>
                                        </c:if>
                                    </c:forEach>
                                </div>
                            </c:if>
                        </c:forEach>

                        <c:if test="${totalAccepted == 0}">
                            <div class="text-center py-5 text-muted">
                                <i class="fas fa-user-plus fa-3x mb-3 opacity-25"></i>
                                <p>Niciun candidat selectat.</p>
                            </div>
                        </c:if>
                    </div>
                </div>
            </div>
        </div>
    </div>
</t:pageTemplate>