<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html lang="ro">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Import Studenți | ULBS</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">

    <style>
        body { background-color: #f8f9fa; }
        .import-card { border-radius: 15px; border: none; }
        .table-container {
            background: white;
            border-radius: 10px;
            padding: 25px;
            margin-bottom: 60px;
            border: 1px solid #dee2e6;
        }
        .table thead th {
            background-color: #0B2F63 !important;
            color: white !important;
            border-bottom: 2px solid #08244a;
            text-transform: uppercase;
            font-size: 0.85rem;
            letter-spacing: 0.5px;
        }
        .bg-success-soft { background-color: #e8f5e9; }
    </style>
</head>
<body>

<jsp:include page="menu.jsp"/>

<main class="container mt-5 pt-5">
    <div class="row justify-content-center">
        <div class="col-md-11">

            <div class="d-flex align-items-center mb-4">
                <div class="bg-primary text-white p-3 rounded-circle me-3 shadow-sm">
                    <i class="fas fa-file-csv fa-2x"></i>
                </div>
                <div>
                    <h2 class="mb-0 text-dark font-weight-bold">Gestionare Import Studenți</h2>
                    <p class="text-muted mb-0">Încarcare date departament in baza de date locala</p>
                </div>
            </div>

            <hr class="mb-5">

            <c:if test="${not empty successMessage}">
                <div class="alert alert-success border-0 shadow-sm mb-4 animate__animated animate__fadeIn">
                    <i class="fas fa-check-double me-2"></i> ${successMessage}
                </div>
            </c:if>

            <div class="card import-card shadow-sm mb-5">
                <div class="card-body p-4">
                    <h5 class="card-title mb-3"><i class="fas fa-upload me-2 text-primary"></i>Pasul 1: Încărcare Fișier CSV</h5>

                    <div class="alert alert-warning border-0 shadow-sm mb-4">
                        <i class="fas fa-exclamation-triangle me-2"></i>

                        <strong>Configurație Fișier:</strong>
                        Salvați din Excel ca <strong>CSV (Comma Delimited)</strong>.

                        Începeți direct cu datele (<u>fără rând de antet</u>).
                        <br>Coloane necesare (1:1 cu tabelul SQL):
                        <span class="badge bg-dark">Nume</span>
                        <span class="badge bg-dark">Email</span>
                        <span class="badge bg-dark">Parolă</span>
                        <span class="badge bg-secondary">MedieAn1</span>
                        <span class="badge bg-secondary">MedieAn2</span>
                        <span class="badge bg-secondary">MedieAn3</span>
                        <span class="badge bg-secondary">MedieAn4</span>
                        <small class="text-muted d-block mt-2">* Mediile sunt opționale (dacă lipsesc, se salvează gol).</small>

                    </div>

                    <form action="${pageContext.request.contextPath}/ImportUsersServlet" method="POST" enctype="multipart/form-data">
                        <div class="row g-3">
                            <div class="col-lg-9">
                                <input type="file" name="file" class="form-control form-control-lg" accept=".csv" required>
                            </div>
                            <div class="col-lg-3">
                                <button class="btn btn-primary btn-lg w-100 shadow-sm" type="submit">
                                    <i class="fas fa-sync-alt me-2"></i>Procesează Tabel
                                </button>
                            </div>
                        </div>
                    </form>
                </div>
            </div>

            <c:if test="${not empty importedUsers}">
                <div class="table-container shadow-sm">
                    <div class="d-flex justify-content-between align-items-center mb-4">
                        <h4 class="mb-0 text-dark"><i class="fas fa-database me-2 text-success"></i>Previzualizare Date Sincronizate</h4>
                        <span class="badge bg-success p-2 px-3 rounded-pill">Total înregistrați: ${importedUsers.size()}</span>
                    </div>

                    <div class="alert alert-info border-0 shadow-sm mb-4">
                        <i class="fas fa-info-circle me-2"></i>
                        Sistemul a mapat coloanele: <span class="badge bg-secondary">Nume</span>, <span class="badge bg-secondary">Email</span> și <span class="badge bg-secondary">Parolă</span>.
                        <br><small class="text-muted">* Datele au fost salvate direct în tabelul <strong>users</strong>.</small>

                    </div>

                    <div class="table-responsive">
                        <table class="table table-bordered table-striped table-hover align-middle mb-0">
                            <thead>
                            <tr>
                                <th class="text-center" style="width: 70px;">#</th>
                                <th>Nume Complet</th>
                                <th>Adresă Email</th>
                                <th class="text-center">Status Inserare SQL</th>
                            </tr>
                            </thead>
                            <tbody>
                            <c:forEach var="user" items="${importedUsers}" varStatus="status">
                                <tr>
                                    <td class="text-center text-muted fw-bold">${status.count}</td>
                                    <td><i class="fas fa-user-circle me-2 text-primary opacity-75"></i>${user.username}</td>
                                    <td><code>${user.email}</code></td>
                                    <td class="text-center">
                                      <span class="badge bg-success-soft text-success border border-success px-3 py-2">
                                           <i class="fas fa-check-circle me-1"></i> Salvat în users
                                           </span>
                                    </td>
                                </tr>
                            </c:forEach>

                            </tbody>
                        </table>
                    </div>
                </div>
            </c:if>

            <c:if test="${not empty error}">
                <div class="alert alert-danger shadow-sm border-0 animate__animated animate__shakeX">
                    <i class="fas fa-times-circle me-2"></i><strong>Eroare la procesare:</strong> ${error}
                </div>
            </c:if>

        </div>
    </div>
</main>


<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>