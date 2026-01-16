<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<header>
    <nav class="navbar navbar-expand-md navbar-dark fixed-top bg-dark shadow">
        <div class="container-fluid">
            <a class="navbar-brand" href="${pageContext.request.contextPath}/">
                <i class="fas fa-graduation-cap me-2"></i>Intership ULBS
            </a>

            <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarCollapse">
                <span class="navbar-toggler-icon"></span>
            </button>

            <div class="collapse navbar-collapse" id="navbarCollapse">
                <ul class="navbar-nav me-auto mb-2 mb-md-0">

                    <c:if test="${pageContext.request.remoteUser != null}">

                        <%-- 1. STUDENT --%>
                        <c:if test="${pageContext.request.isUserInRole('STUDENT')}">
                            <li class="nav-item">
                                <a class="nav-link" href="${pageContext.request.contextPath}/AccountServlet">
                                    <i class="fas fa-user-circle me-1"></i> Profilul Meu (CV)
                                </a>
                            </li>
                            <li class="nav-item">
                                <a class="nav-link" href="${pageContext.request.contextPath}/JobServlet">
                                    <i class="fas fa-list-ul me-1"></i> Lista Joburi
                                </a>
                            <li class="nav-item">
                            <a class="nav-link" href="${pageContext.request.contextPath}/JobServlet?view=status">
                                    <i class="fas fa-tasks me-1"></i> Status Joburi
                                </a>
                            </li>
                            </li>
                            <li class="nav-item">
                                <a class="nav-link ${pageContext.request.requestURI.contains('messages.jsp') ? 'active' : ''}"
                                   href="${pageContext.request.contextPath}/MessagesServlet">
                                    <i class="fas fa-envelope me-1"></i> Mesajele Mele
                                </a>
                            </li>
                            <li class="nav-item">
                                <a class="nav-link" href="${pageContext.request.contextPath}/GradesServlet">
                                    <i class="fas fa-history me-1"></i> Note Studenti
                                </a>
                            </li>
                        </c:if>

                        <%-- 2. COMPANIE --%>
                        <c:if test="${pageContext.request.isUserInRole('COMPANIE')}">

                            <li class="nav-item">
                                <a class="nav-link" href="${pageContext.request.contextPath}/JobServlet">
                                    <i class="fas fa-history me-1"></i> Joburi
                                </a>
                            </li>

                            <li class="nav-item">
                                <a class="nav-link" href="${pageContext.request.contextPath}/GradesServlet">
                                    <i class="fas fa-history me-1"></i> Note Studenti
                                </a>
                            </li>
                            <li class="nav-item">
                                <a class="nav-link ${pageContext.request.requestURI.contains('messages.jsp') ? 'active' : ''}"
                                   href="${pageContext.request.contextPath}/MessagesServlet">
                                    <i class="fas fa-envelope me-1"></i> Mesajele Mele
                                </a>
                            </li>
                            <li class="nav-item">
                                <a class="nav-link ${pageContext.request.requestURI.contains('MyAccount') ? 'active' : ''}"
                                   href="${pageContext.request.contextPath}/MyAccount">
                                    <i class="fas fa-user-tie me-1"></i> Profil Companie
                                </a>
                            </li>

                        </c:if>


                        <%-- 3. DEPARTAMENT --%>
                        <c:if test="${pageContext.request.isUserInRole('DEPARTAMENT')}">
                            <li class="nav-item">
                                <a class="nav-link" href="${pageContext.request.contextPath}/JobServlet">
                                    <i class="fas fa-list-ul me-1"></i> Lista Joburi
                                </a>
                            </li>
                            <li class="nav-item">
                                <a class="nav-link text-warning" href="${pageContext.request.contextPath}/JobApprovalServlet">
                                    <i class="fas fa-check-double me-1"></i> Aprobari Joburi
                                </a>
                            </li>
                            <li class="nav-item">
                                <a class="nav-link text-warning" href="${pageContext.request.contextPath}/ImportUsersServlet">
                                    <i class="fas fa-file-import me-1"></i> Import Studenti (CSV)
                                </a>
                            </li>

                            <li class="nav-item">
                                <a class="nav-link text-info" href="${pageContext.request.contextPath}/UnassignedStudentsServlet">
                                    <i class="fas fa-user-clock me-1"></i> Studenti fara Job
                                </a>
                            </li>

                            <li class="nav-item">
                                <a class="nav-link" href="${pageContext.request.contextPath}/UsersServlet">
                                    <i class="fas fa-users-cog me-1"></i> Gestiune Utilizatori
                                </a>
                            </li>
                            <li class="nav-item">
                                <a class="nav-link ${pageContext.request.requestURI.contains('MyAccount') ? 'active' : ''}"
                                   href="${pageContext.request.contextPath}/MyAccount">
                                    <i class="fas fa-user-cog me-1"></i> My Account
                                </a>
                            </li>
                            <li class="nav-item">
                                <a class="nav-link" href="${pageContext.request.contextPath}/GradesServlet">
                                    <i class="fas fa-history me-1"></i> Note Studenti
                                </a>
                            </li>
                        </c:if>

                    </c:if>
                </ul>

                <ul class="navbar-nav">
                    <li class="nav-item">
                        <c:choose>
                            <c:when test="${pageContext.request.remoteUser == null}">
                                <a class="nav-link btn btn-outline-light px-3" href="${pageContext.request.contextPath}/Login">
                                    <i class="fas fa-sign-in-alt me-1"></i> Login
                                </a>
                            </c:when>
                            <c:otherwise>
                                <span class="navbar-text me-3 text-light">
                                     <strong>${pageContext.request.remoteUser}</strong>
                                </span>
                                <a class="btn btn-sm btn-danger" href="${pageContext.request.contextPath}/Logout">
                                    <i class="fas fa-sign-out-alt"></i> Logout
                                </a>
                            </c:otherwise>
                        </c:choose>
                    </li>
                </ul>
            </div>
        </div>
    </nav>
</header>