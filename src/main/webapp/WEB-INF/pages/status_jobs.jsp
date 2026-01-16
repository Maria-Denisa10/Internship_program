<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>

<t:pageTemplate pageTitle="Status Joburi">

    <div class="container mt-4">

        <div class="d-flex justify-content-between align-items-center mb-4">
            <h2>Status Joburi</h2>
        </div>

        <div class="row">
            <div class="col-12">

                <c:choose>
                    <c:when test="${not empty statuses}">

                        <div class="card shadow-sm border-primary">
                            <div class="card-header bg-primary text-white">
                                <h5 class="mb-0">Aplicatiile mele</h5>
                            </div>

                            <div class="card-body p-0">
                                <table class="table table-hover mb-0">
                                    <thead class="table-light">
                                    <tr>
                                        <th>Job</th>
                                        <th>Firma</th>
                                        <th>Status</th>
                                    </tr>
                                    </thead>
                                    <tbody>
                                    <c:forEach var="row" items="${statuses}">
                                        <tr>
                                            <td>${row[0]}</td>
                                            <td>${row[1]}</td>
                                            <td>
                                                <c:choose>
                                                    <c:when test="${row[2] == 'ACCEPTED'}">
                                                        <span class="badge bg-success">Acceptat</span>
                                                    </c:when>
                                                    <c:when test="${row[2] == 'REJECTED'}">
                                                        <span class="badge bg-danger">Respins</span>
                                                    </c:when>
                                                    <c:otherwise>
                                                            <span class="badge bg-warning text-dark">
                                                                In asteptare
                                                            </span>
                                                    </c:otherwise>
                                                </c:choose>
                                            </td>
                                        </tr>
                                    </c:forEach>
                                    </tbody>
                                </table>
                            </div>
                        </div>

                    </c:when>

                    <c:otherwise>
                        <div class="alert alert-info">
                            Nu ai aplicat inca la niciun job.
                        </div>
                    </c:otherwise>
                </c:choose>

            </div>
        </div>

    </div>

</t:pageTemplate>