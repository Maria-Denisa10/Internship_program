<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>

<t:pageTemplate pageTitle="Evidență Studenți Fără Job">
    <div class="container mt-4">
        <div class="card shadow">
                <%-- Header Section --%>
            <div class="card-header bg-danger text-white d-flex justify-content-between align-items-center">
                <h4 class="mb-0">Studenti nealocati (din lista de import)</h4>
                <a href="${pageContext.request.contextPath}/UnassignedStudentsServlet?action=export"
                   class="btn btn-light btn-sm"
                   title="Descarcă lista în format Excel">
                    <i class="fas fa-file-download"></i> Descarca Excel
                </a>
            </div>

            <div class="card-body">
                    <%-- Success Message --%>
                <c:if test="${param.success != null}">
                    <div class="alert alert-success alert-dismissible fade show" role="alert">
                        <strong>Succes!</strong> Operațiunea a fost realizată cu succes.
                        <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
                    </div>
                </c:if>

                    <%-- Students Table --%>
                <div class="table-responsive">
                    <table class="table table-striped table-hover align-middle">
                        <thead class="table-light">
                        <tr>
                            <th scope="col">Nume Student</th>
                            <th scope="col">Email</th>
                            <th scope="col" class="text-center">Acțiune</th>
                        </tr>
                        </thead>
                        <tbody>
                        <c:forEach var="s" items="${unassignedStudents}">
                            <tr>
                                <td><c:out value="${s.username}"/></td>
                                <td><c:out value="${s.email}"/></td>
                                <td class="text-center">
                                    <c:choose>
                                        <c:when test="${s.description == 'REPARTIZAT_FACULTATE'}">
                                            <button type="button"
                                                    class="btn btn-success btn-sm disabled"
                                                    style="width: 250px;"
                                                    aria-disabled="true">
                                                <i class="fas fa-check-circle me-1"></i> Repartizat în cadrul Facultătii
                                            </button>
                                        </c:when>

                                        <c:otherwise>
                                            <form action="${pageContext.request.contextPath}/UnassignedStudentsServlet" method="POST" class="m-0">
                                                <input type="hidden" name="email" value="<c:out value='${s.email}'/>">
                                                <input type="hidden" name="nume" value="<c:out value='${s.username}'/>">
                                                <button type="submit"
                                                        class="btn btn-warning btn-sm"
                                                        style="width: 250px;"
                                                        title="Repartizează acest student la facultate">
                                                    <i class="fas fa-university me-1"></i> Repartizează la Facultate
                                                </button>
                                            </form>
                                        </c:otherwise>
                                    </c:choose>
                                </td>
                            </tr>
                        </c:forEach>

                        <c:if test="${empty unassignedStudents}">
                            <tr>
                                <td colspan="3" class="text-center text-muted py-4">
                                    <i class="fas fa-info-circle me-1"></i> Toti studentii importati au fost deja acceptati de firme sau repartizati.
                                </td>
                            </tr>
                        </c:if>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </div>
</t:pageTemplate>