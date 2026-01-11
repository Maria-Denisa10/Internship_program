<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<header>
    <nav class="navbar navbar-expand-md navbar-dark fixed-top shadow-sm" style="background-color:#0B2F63;">
        <div class="container-fluid">

            <div class="navbar-brand">
                <img src="<c:url value='/resources/img/ulbs_logo.png'/>" alt="ULBS Logo" style="height: 35px; width: auto;">
                ULBS SIBIU
            </div>

            <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarCollapse"
                    aria-controls="navbarCollapse" aria-expanded="false" aria-label="Toggle navigation">
                <span class="navbar-toggler-icon"></span>
            </button>

            <div class="collapse navbar-collapse" id="navbarCollapse">
                <ul class="navbar-nav me-auto mb-2 mb-md-0">
                    <c:if test="${pageContext.request.userPrincipal != null}">

                        <c:if test="${!pageContext.request.isUserInRole('DEPARTAMENT')}">
                            <li class="nav-item">
                                <a class="nav-link ${pageContext.request.requestURI.endsWith('/UsersServlet') ? 'active' : ''}"
                                   href="${pageContext.request.contextPath}/UsersServlet">
                                    <i class="fas fa-users me-1"></i> Utilizatori
                                </a>
                            </li>

                            <li class="nav-item">
                                <a class="nav-link ${pageContext.request.requestURI.endsWith('/dashboard.jsp') ? ' active' : ''}"
                                   href="${pageContext.request.contextPath}/JobServlet">
                                    <i class="fas fa-tachometer-alt me-1"></i> Dashboard
                                </a>
                            </li>
                            <li class="nav-item">
                                <a class="nav-link ${pageContext.request.requestURI.contains('JobApprovalServlet') ? ' active' : ''}"
                                   href="${pageContext.request.contextPath}/JobApprovalServlet">
                                    <i class="fas fa-check-circle me-1"></i> Joburi
                                </a>
                            </li>

                            <li class="nav-item">
                                <a class="nav-link ${pageContext.request.requestURI.endsWith('/AccountServlet') ? ' active' : ''}"
                                   href="${pageContext.request.contextPath}/AccountServlet">
                                    <i class="fas fa-user-circle me-1"></i> My Account
                                </a>
                            </li>
                        </c:if>

                        <c:if test="${pageContext.request.isUserInRole('DEPARTAMENT')}">
                            <%-- Link Joburi --%>
                            <li class="nav-item">
                                <a class="nav-link ${pageContext.request.requestURI.contains('JobApprovalServlet') ? 'active' : ''}"
                                   href="${pageContext.request.contextPath}/JobApprovalServlet">
                                    <i class="fas fa-briefcase me-1"></i> Joburi
                                </a>
                            </li>
                            <li class="nav-item">
                                <a class="nav-link ${pageContext.request.requestURI.contains('ImportUsersServlet') ? 'active' : ''}"
                                   href="${pageContext.request.contextPath}/ImportUsersServlet">
                                    <i class="fas fa-file-import me-1"></i> Import Studenți
                                </a>
                            </li>
                        </c:if>

                        <li class="nav-item">
                            <a class="nav-link ${pageContext.request.requestURI.contains('GradesServlet') ? 'active' : ''}"
                               href="${pageContext.request.contextPath}/GradesServlet">
                                <i class="fas fa-star me-1"></i> Note Studenti
                            </a>
                        </li>
                    </c:if>
                </ul>


                <ul class="navbar-nav">
                    <li class="nav-item">
                        <c:choose>
                            <c:when test="${pageContext.request.userPrincipal == null}">
                                <a class="nav-link btn btn-outline-light px-3" href="${pageContext.request.contextPath}/Login">Login</a>
                            </c:when>
                            <c:otherwise>
                                <a class="nav-link text-white" href="${pageContext.request.contextPath}/Logout">
                                    <i class="fas fa-sign-out-alt me-1"></i>
                                        ${pageContext.request.userPrincipal.name} (Logout)
                                </a>
                            </c:otherwise>
                        </c:choose>
                    </li>
                </ul>
            </div>
        </div>
    </nav>
</header>