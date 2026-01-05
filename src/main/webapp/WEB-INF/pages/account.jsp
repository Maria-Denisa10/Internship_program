<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<t:pageTemplate pageTitle="My Account">
    <div class="container mt-5">
        <div class="card shadow mx-auto" style="max-width: 600px;">
            <div class="card-header bg-primary text-white">
                <h3 class="mb-0"><i class="fas fa-user-circle"></i> Contul Meu</h3>
            </div>
            <div class="card-body">
                <div class="row mb-3">
                    <div class="col-sm-4 text-muted">Utilizator:</div>
                    <div class="col-sm-8">
                        <strong>${user.username}</strong>
                    </div>
                </div>
                <div class="row mb-3">
                    <div class="col-sm-4 text-muted">Email:</div>
                    <div class="col-sm-8">${user.email}</div>
                </div>
                <hr>
                <div class="d-grid">
                    <a href="${pageContext.request.contextPath}/JobServlet"
                       class="btn btn-secondary">
                        Inapoi la Dashboard
                    </a>
                </div>
            </div>
        </div>
    </div>
</t:pageTemplate>
