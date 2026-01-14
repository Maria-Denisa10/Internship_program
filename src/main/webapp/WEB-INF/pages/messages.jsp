<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>

<t:pageTemplate pageTitle="Mesajele Mele">
    <div class="container mt-5">
        <h2 class="mb-4 fw-bold text-dark">
            <i class="fas fa-envelope-open-text text-primary me-2"></i>Inbox Mesaje
        </h2>

        <c:choose>
            <c:when test="${not empty mesaje}">
                <div class="row">


                        <%-- SECȚIUNEA DE AFIȘARE MESAJE --%>
                    <div class="row">
                        <c:forEach var="m" items="${mesaje}">
                            <div class="col-12 mb-3">
                                <div class="card shadow-sm border-0 border-start border-4 border-primary">
                                    <div class="card-body p-4">
                                            <%-- Header Mesaj: Titlu și Dată --%>
                                        <div class="d-flex justify-content-between align-items-start mb-2">
                                            <h5 class="fw-bold text-primary mb-0">${m.titlu}</h5>
                                            <span class="badge bg-light text-muted border px-3 py-2">
                            <i class="far fa-clock me-1"></i> ${m.formattedDate}
                        </span>
                                        </div>

                                            <%-- Conținut Mesaj --%>
                                        <p class="text-dark mb-3" style="white-space: pre-wrap;">${m.continut}</p>

                                        <hr class="opacity-10">

                                            <%-- Footer Mesaj: Expeditor și Buton Răspunde --%>
                                        <div class="d-flex justify-content-between align-items-center">
                                            <small class="text-muted">Expeditor: <strong>${m.expeditorEmail}</strong></small>

                                                <%-- BUTON RĂSPUNDE --%>
                                            <button type="button" class="btn btn-sm btn-outline-primary rounded-pill shadow-sm"
                                                    data-bs-toggle="modal" data-bs-target="#replyModal${m.id}">
                                                <i class="fas fa-reply me-1"></i> Raspunde
                                            </button>
                                        </div>
                                    </div>
                                </div>
                            </div>

                            <div class="modal fade" id="replyModal${m.id}" tabindex="-1" aria-labelledby="replyLabel${m.id}" aria-hidden="true">
                                <div class="modal-dialog modal-dialog-centered">
                                    <div class="modal-content border-0 shadow">
                                        <div class="modal-header bg-dark text-white">
                                            <h5 class="modal-title fw-bold" id="replyLabel${m.id}">
                                                <i class="fas fa-reply me-2"></i>Raspunde catre ${m.expeditorEmail}
                                            </h5>
                                            <button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal" aria-label="Close"></button>
                                        </div>

                                        <form action="${pageContext.request.contextPath}/SendMessageServlet" method="POST">
                                            <input type="hidden" name="sursa" value="messages">
                                            <div class="modal-body p-4 text-start">
                                                    <%-- Destinatarul devine cel care a trimis mesajul inițial --%>
                                                <input type="hidden" name="destinatarEmail" value="${m.expeditorEmail}">

                                                <div class="mb-3">
                                                    <label class="form-label fw-bold">Subiect</label>
                                                    <input type="text" name="titlu" class="form-control"
                                                           value="RE: ${m.titlu}" required>
                                                </div>

                                                <div class="mb-3">
                                                    <label class="form-label fw-bold">Mesajul tau</label>
                                                    <textarea name="continut" class="form-control" rows="6"
                                                              placeholder="Scrie raspunsul tau aici..." required></textarea>
                                                </div>
                                            </div>

                                            <div class="modal-footer bg-light">
                                                <button type="button" class="btn btn-secondary rounded-pill px-4" data-bs-dismiss="modal">Inchide</button>
                                                <button type="submit" class="btn btn-primary rounded-pill px-4 shadow-sm">
                                                    Trimite Raspuns <i class="fas fa-paper-plane ms-1"></i>
                                                </button>
                                            </div>
                                        </form>
                                    </div>
                                </div>
                            </div>
                        </c:forEach>
                    </div>



                </div>
            </c:when>
            <c:otherwise>
                <div class="text-center py-5">
                    <i class="fas fa-ghost fa-3x text-muted opacity-25 mb-3"></i>
                    <p class="text-muted">Nu ai primit niciun mesaj .</p>
                </div>
            </c:otherwise>
        </c:choose>
    </div>
</t:pageTemplate>