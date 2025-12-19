<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<header>
    <%-- Am schimbat bg-ulbs-blue cu bg-primary pentru albastru, sau poți folosi style pentru albastru ULBS --%>
    <nav class="navbar navbar-expand-md navbar-dark fixed-top shadow-sm" style="background-color:#0B2F63;">
        <div class="container-fluid">

            <a class="navbar-brand" href="<c:url value='/'/>">
                <img src="<c:url value='/resources/img/ulbs_logo.png'/>"
                     alt="ULBS Logo"
                     style="height: 35px; width: auto;">
                ULBS SIBIU
            </a>

            <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarCollapse"
                    aria-controls="navbarCollapse" aria-expanded="false" aria-label="Toggle navigation">

                <span class="navbar-toggler-icon"></span>
            </button>

            <div class="collapse navbar-collapse" id="navbarCollapse">
                <ul class="navbar-nav me-auto mb-2 mb-md-0">
                    <c:if test="${pageContext.request.userPrincipal != null}">
                        <li class="nav-item">
                            <a class="nav-link ${pageContext.request.requestURI.endsWith('/UsersServlet') ? 'active' : ''}"
                               href="${pageContext.request.contextPath}/UsersServlet">
                                <i class="fas fa-users me-1"></i> Utilizatori
                            </a>
                        </li>
                    </c:if>
                </ul>

                <ul class="navbar-nav me-auto mb-2 mb-md-0">
                    <c:if test="${pageContext.request.userPrincipal != null}">
                        <li class="nav-item">
                            <a class="nav-link ${pageContext.request.requestURI.substring(pageContext.request.requestURI.lastIndexOf("/")) eq '/dashboard.jsp' ? ' active' : ''}"
                               href="${pageContext.request.contextPath}JobServlet"> Dashboard </a>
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
                                    <i class="fas fa-user-circle me-1"></i>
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