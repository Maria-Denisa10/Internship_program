<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<t:pageTemplate pageTitle="My Account - Company">
    <div class="container mt-5">
        <div class="card shadow mx-auto" style="max-width: 600px;">
            <div class="card-header bg-success text-white">
                <h3 class="mb-0">
                    <i class="fas fa-building"></i> Cont Firmă
                </h3>
            </div>

            <div class="card-body">
                <div class="row mb-3">
                    <div class="col-sm-4 text-muted">Firmă:</div>
                    <div class="col-sm-8">
                        <strong>${user.companyName}</strong>
                    </div>
                </div>

                <div class="row mb-3">
                    <div class="col-sm-4 text-muted">Email:</div>
                    <div class="col-sm-8">${user.email}</div>
                </div>

                <div class="row mb-3">
                    <div class="col-sm-4 text-muted">Persoană contact:</div>
                    <div class="col-sm-8">${user.contactPerson}</div>
                </div>

                <hr>

                <div class="d-grid">
                    <a href="${pageContext.request.contextPath}/CompanyDashboard"
                       class="btn btn-secondary">
                        Înapoi la Dashboard
                    </a>
                </div>
            </div>
        </div>
    </div>
</t:pageTemplate>
