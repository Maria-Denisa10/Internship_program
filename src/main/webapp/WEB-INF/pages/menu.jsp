<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<meta charset="UTF-8">
<header>
    <nav class="navbar navbar-expand-md navbar-dark fixed-top bg-dark shadow">
        <div class="container-fluid">
            <a class="navbar-brand" href="${pageContext.request.contextPath}/">
                <span class="me-2">&#127891;</span>Intership ULBS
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
                                    <span class="me-2">&#128100;</span>Profilul Meu (CV)
                                </a>
                            </li>
                            <li class="nav-item">
                                <a class="nav-link" href="${pageContext.request.contextPath}/JobServlet">
                                    <span class="me-2">&#128188;</span>Lista Joburi
                                </a>
                            <li class="nav-item">
                            <a class="nav-link" href="${pageContext.request.contextPath}/JobServlet?view=status">
                                <span class="me-1">&#128203;</span> Status Joburi
                                </a>
                            </li>
                            </li>
                            <li class="nav-item">
                                <a class="nav-link ${pageContext.request.requestURI.contains('messages.jsp') ? 'active' : ''}"
                                   href="${pageContext.request.contextPath}/MessagesServlet">
                                    <span class="me-2">&#128233;</span>Mesajele Mele
                                </a>
                            </li>
                            <li class="nav-item">
                                <a class="nav-link" href="${pageContext.request.contextPath}/GradesServlet">
                                    <span class="me-2">&#127891;</span>Note Studenti
                                </a>
                            </li>
                        </c:if>

                        <%-- 2. COMPANIE --%>
                        <c:if test="${pageContext.request.isUserInRole('COMPANIE')}">

                            <li class="nav-item">
                                <a class="nav-link" href="${pageContext.request.contextPath}/JobServlet">
                                    <span class="me-2">&#128221;</span>Joburi
                                </a>
                            </li>

                            <li class="nav-item">
                                <a class="nav-link" href="${pageContext.request.contextPath}/GradesServlet">
                                    <span class="me-2">&#127891;</span>Note Studenti
                                </a>
                            </li>
                            <li class="nav-item">
                                <a class="nav-link ${pageContext.request.requestURI.contains('messages.jsp') ? 'active' : ''}"
                                   href="${pageContext.request.contextPath}/MessagesServlet">
                                    <span class="me-2">&#128233;</span>Mesajele Mele
                                </a>
                            </li>
                            <li class="nav-item">
                                <a class="nav-link ${pageContext.request.requestURI.contains('MyAccountCompany') ? 'active' : ''}"
                                   href="${pageContext.request.contextPath}/MyAccountCompany">
                                    <i class="fas fa-user-tie me-1"></i> Profil Companie
                                </a>
                            </li>


                        </c:if>


                        <%-- 3. DEPARTAMENT --%>
                        <c:if test="${pageContext.request.isUserInRole('DEPARTAMENT')}">
                            <li class="nav-item">
                                <a class="nav-link" href="${pageContext.request.contextPath}/JobServlet">
                                    <span class="me-2">&#128221;</span>Lista Joburi
                                </a>
                            </li>
                            <li class="nav-item">
                                <a class="nav-link text-warning" href="${pageContext.request.contextPath}/JobApprovalServlet">
                                    <span class="me-2">&#9989;</span>Aprobari Joburi
                                </a>
                            </li>
                            <li class="nav-item">
                                <a class="nav-link text-warning" href="${pageContext.request.contextPath}/ImportUsersServlet">
                                    <span class="me-2">&#128197;</span>Import Studenti (CSV)
                                </a>
                            </li>

                            <li class="nav-item">
                                <a class="nav-link text-info" href="${pageContext.request.contextPath}/UnassignedStudentsServlet">
                                    <span class="me-2">&#9203;</span>Studenti fara Job
                                </a>
                            </li>

                            <li class="nav-item">
                                <a class="nav-link" href="${pageContext.request.contextPath}/UsersServlet">
                                    <span class="me-2">&#128101;</span>Gestiune Utilizatori
                                </a>
                            </li>
                            <li class="nav-item">
                                <a class="nav-link ${pageContext.request.requestURI.contains('MyAccount') ? 'active' : ''}"
                                   href="${pageContext.request.contextPath}/MyAccount">
                                    <span class="me-2">&#9881;</span>My Account
                                </a>
                            </li>
                            <li class="nav-item">
                                <a class="nav-link" href="${pageContext.request.contextPath}/GradesServlet">
                                    <span class="me-2">&#127891;</span>Note Studenti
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
                                    <span class="me-2">&#128273;</span>Login
                                </a>
                            </c:when>
                            <c:otherwise>
                                <span class="navbar-text me-3 text-light">
                                     <strong>${pageContext.request.remoteUser}</strong>
                                </span>
                                <a class="btn btn-sm btn-danger" href="${pageContext.request.contextPath}/Logout">
                                    <span class="me-1">&#10162;</span>Logout
                                </a>
                            </c:otherwise>
                        </c:choose>
                    </li>
                </ul>
            </div>
        </div>
    </nav>
</header>