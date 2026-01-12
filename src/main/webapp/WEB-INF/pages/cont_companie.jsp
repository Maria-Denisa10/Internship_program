<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<!DOCTYPE html>
<html lang="ro">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Dashboard Companie</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://kit.fontawesome.com/a076d05399.js" crossorigin="anonymous"></script>

    <style>
        /* Stiluri minimale pentru efecte vizuale */
        .hover-effect:hover {
            transform: translateY(-5px);
            transition: transform 0.3s ease;
            box-shadow: 0 4px 15px rgba(0,0,0,0.1) !important;
        }
        .nav-link { cursor: pointer; }
    </style>
</head>
<body class="bg-light">

<nav class="navbar navbar-expand-lg navbar-dark bg-dark mb-4 shadow">
    <div class="container">
        <a class="navbar-brand" href="#">
            <i class="fas fa-building text-warning"></i> Portal Companie
        </a>
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarContent">
            <span class="navbar-toggler-icon"></span>
        </button>

        <div class="collapse navbar-collapse" id="navbarContent">
            <ul class="navbar-nav me-auto mb-2 mb-lg-0">
                <li class="nav-item">
                    <a class="nav-link active" id="nav-jobs" onclick="switchTab('jobs')">
                        <i class="fas fa-briefcase"></i> Joburile Mele
                    </a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" id="nav-grading" onclick="switchTab('grading')">
                        <i class="fas fa-user-graduate"></i> Practică & Note
                    </a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" id="nav-profile" onclick="switchTab('profile')">
                        <i class="fas fa-id-card"></i> Profil Companie
                    </a>
                </li>
            </ul>
            <span class="navbar-text text-white me-3">
                Logat ca: <strong>${user.companyName}</strong>
            </span>
            <a href="${pageContext.request.contextPath}/logout" class="btn btn-outline-danger btn-sm">
                <i class="fas fa-sign-out-alt"></i> Logout
            </a>
        </div>
    </div>
</nav>

<div class="container">

    <div id="section-jobs">
        <div class="d-flex justify-content-between align-items-center mb-4">
            <h3><i class="fas fa-list"></i> Lista Joburi Publicate</h3>
            <button class="btn btn-success" data-bs-toggle="modal" data-bs-target="#modalCreateJob">
                <i class="fas fa-plus-circle"></i> Adaugă Job Nou
            </button>
        </div>

        <div class="row">
            <c:forEach var="job" items="${jobList}">
                <div class="col-md-4 mb-4">
                    <div class="card h-100 shadow-sm hover-effect border-0">
                        <div class="card-body">
                            <div class="d-flex justify-content-between">
                                <h5 class="card-title text-primary fw-bold">${job.title}</h5>
                                <span class="badge bg-${job.status_departament == 'APPROVED' ? 'success' : 'secondary'}">
                                        ${job.status_departament}
                                </span>
                            </div>

                            <h6 class="card-subtitle mb-3 text-muted mt-2">
                                <i class="fas fa-chair"></i> Locuri: ${job.seats}
                            </h6>
                            <p class="card-text text-truncate" style="max-height: 50px;">${job.description}</p>

                            <button class="btn btn-outline-primary w-100 mt-3"
                                    data-bs-toggle="modal"
                                    data-bs-target="#detailsModal-${job.id}">
                                <i class="fas fa-eye"></i> Vezi Detalii & Aplicanți
                            </button>
                        </div>
                        <div class="card-footer bg-white text-muted small">
                            Deadline aplicare: <fmt:formatDate value="${job.deadlineDate}" pattern="dd.MM.yyyy"/>
                        </div>
                    </div>
                </div>

                <div class="modal fade" id="detailsModal-${job.id}" tabindex="-1" aria-hidden="true">
                    <div class="modal-dialog modal-lg modal-dialog-scrollable">
                        <div class="modal-content">
                            <div class="modal-header bg-primary text-white">
                                <h5 class="modal-title">${job.title}</h5>
                                <button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal"></button>
                            </div>

                            <div class="modal-body">
                                <div class="p-3 mb-4 bg-light rounded border-start border-4 border-primary">
                                    <h6 class="fw-bold"><i class="fas fa-info-circle"></i> Descriere detaliată</h6>
                                    <p class="mt-2" style="white-space: pre-line;">${job.description}</p>
                                    <hr>
                                    <div class="row text-sm">
                                        <div class="col-md-6"><strong>Data Începere:</strong> <fmt:formatDate value="${job.startDate}" pattern="dd.MM.yyyy"/></div>
                                        <div class="col-md-6"><strong>Ultima zi de aplicare:</strong> <fmt:formatDate value="${job.deadlineDate}" pattern="dd.MM.yyyy"/></div>
                                    </div>
                                </div>

                                <h5 class="mt-4 border-bottom pb-2"><i class="fas fa-users"></i> Studenți Aplicanți</h5>

                                <div class="table-responsive">
                                    <table class="table table-hover align-middle mt-2">
                                        <thead class="table-secondary">
                                        <tr>
                                            <th>Nume Student</th>
                                            <th>CV</th>
                                            <th>Status</th>
                                            <th>Acțiuni</th>
                                        </tr>
                                        </thead>
                                        <tbody>
                                        <c:forEach var="app" items="${job.applicants}">
                                            <tr>
                                                <td>
                                                    <div class="fw-bold">${app.studentName}</div>
                                                    <small class="text-muted">${app.studentEmail}</small>
                                                </td>
                                                <td>
                                                    <a href="${pageContext.request.contextPath}/viewCV?studentId=${app.studentId}" target="_blank" class="btn btn-sm btn-info text-white">
                                                        <i class="fas fa-file-pdf"></i>
                                                    </a>
                                                </td>
                                                <td>
                                                        <span class="badge bg-${app.status == 'ACCEPTED' ? 'success' : (app.status == 'REJECTED' ? 'danger' : 'warning text-dark')}">
                                                                ${app.status}
                                                        </span>
                                                </td>
                                                <td>
                                                    <c:if test="${app.status == 'PENDING'}">
                                                        <form action="${pageContext.request.contextPath}/processApp" method="post" style="display:inline;">
                                                            <input type="hidden" name="appId" value="${app.id}">
                                                            <button type="submit" name="decision" value="ACCEPTED" class="btn btn-sm btn-success" title="Acceptă"><i class="fas fa-check"></i></button>
                                                            <button type="submit" name="decision" value="REJECTED" class="btn btn-sm btn-danger" title="Respinge"><i class="fas fa-times"></i></button>
                                                        </form>
                                                    </c:if>
                                                </td>
                                            </tr>
                                        </c:forEach>
                                        <c:if test="${empty job.applicants}">
                                            <tr><td colspan="4" class="text-center text-muted p-3">Nu există aplicanți momentan.</td></tr>
                                        </c:if>
                                        </tbody>
                                    </table>
                                </div>
                            </div>
                            <div class="modal-footer">
                                <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Închide</button>
                            </div>
                        </div>
                    </div>
                </div>
            </c:forEach>
        </div>
    </div>

    <div id="section-grading" style="display: none;">
        <div class="card shadow border-0">
            <div class="card-header bg-warning text-dark d-flex justify-content-between align-items-center">
                <h4 class="mb-0"><i class="fas fa-graduation-cap"></i> Catalog Note Studenți</h4>
                <small>Studenții acceptați la compania dvs.</small>
            </div>
            <div class="card-body">
                <form action="${pageContext.request.contextPath}/saveGrades" method="POST">
                    <div class="table-responsive">
                        <table class="table table-bordered table-striped align-middle">
                            <thead class="table-dark">
                            <tr>
                                <th>Student</th>
                                <th>Job Alocat</th>
                                <th>Departament</th>
                                <th style="width: 150px;">Nota (1-10)</th>
                            </tr>
                            </thead>
                            <tbody>
                            <c:forEach var="student" items="${acceptedStudentsList}">
                                <tr>
                                    <td>
                                        <span class="fw-bold">${student.studentName}</span><br>
                                        <small class="text-muted">${student.studentEmail}</small>
                                    </td>
                                    <td>${student.jobTitle}</td>
                                    <td>${student.department}</td>
                                    <td>
                                        <input type="number"
                                               name="grade_${student.applicationId}"
                                               value="${student.grade}"
                                               min="1" max="10"
                                               class="form-control text-center fw-bold border-warning"
                                               placeholder="-">
                                    </td>
                                </tr>
                            </c:forEach>
                            <c:if test="${empty acceptedStudentsList}">
                                <tr><td colspan="4" class="text-center p-4">Nu aveți studenți acceptați încă pentru a fi notați.</td></tr>
                            </c:if>
                            </tbody>
                        </table>
                    </div>
                    <div class="d-grid gap-2 d-md-flex justify-content-md-end mt-4">
                        <button type="submit" class="btn btn-primary btn-lg px-5">
                            <i class="fas fa-save"></i> Salvează Notele
                        </button>
                    </div>
                </form>
            </div>
        </div>
    </div>

    <div id="section-profile" style="display: none;">
        <div class="container mt-4">
            <div class="card shadow mx-auto border-0" style="max-width: 600px;">
                <div class="card-header bg-success text-white">
                    <h3 class="mb-0">
                        <i class="fas fa-building"></i> Detalii Cont Firmă
                    </h3>
                </div>

                <div class="card-body p-4">
                    <div class="row mb-3 border-bottom pb-2">
                        <div class="col-sm-4 text-muted">Nume Firmă:</div>
                        <div class="col-sm-8">
                            <strong class="text-success">${user.companyName}</strong>
                        </div>
                    </div>

                    <div class="row mb-3 border-bottom pb-2">
                        <div class="col-sm-4 text-muted">Email:</div>
                        <div class="col-sm-8">${user.email}</div>
                    </div>

                    <div class="row mb-3">
                        <div class="col-sm-4 text-muted">Persoană contact:</div>
                        <div class="col-sm-8">${user.contactPerson}</div>
                    </div>

                    <div class="alert alert-info mt-3">
                        <i class="fas fa-info-circle"></i> Pentru a modifica aceste date, vă rugăm contactați administratorul platformei.
                    </div>
                </div>
            </div>
        </div>
    </div>

</div> <div class="modal fade" id="modalCreateJob" tabindex="-1">
    <div class="modal-dialog">
        <form action="${pageContext.request.contextPath}/createJob" method="POST">
            <div class="modal-content">
                <div class="modal-header bg-success text-white">
                    <h5 class="modal-title">Publică un Job Nou</h5>
                    <button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal"></button>
                </div>
                <div class="modal-body">
                    <div class="mb-3">
                        <label class="form-label fw-bold">Titlu Job</label>
                        <input type="text" name="title" class="form-control" placeholder="ex: Junior Java Dev" required>
                    </div>
                    <div class="mb-3">
                        <label class="form-label fw-bold">Descriere</label>
                        <textarea name="description" class="form-control" rows="4" placeholder="Cerințe, responsabilități..." required></textarea>
                    </div>
                    <div class="row">
                        <div class="col-md-6 mb-3">
                            <label class="form-label fw-bold">Locuri disponibile</label>
                            <input type="number" name="seats" class="form-control" min="1" required>
                        </div>
                        <div class="col-md-6 mb-3">
                            <label class="form-label fw-bold">Deadline Aplicare</label>
                            <input type="date" name="deadline" class="form-control" max="2026-06-27" required>
                            <small class="text-danger" style="font-size: 0.8rem;">Max: 27.06.2026</small>
                        </div>
                    </div>
                </div>
                <div class="modal-footer">
                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Anulează</button>
                    <button type="submit" class="btn btn-success">Publică Jobul</button>
                </div>
            </div>
        </form>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>

<script>
    function switchTab(tabName) {
        // 1. Ascundem toate secțiunile
        document.getElementById('section-jobs').style.display = 'none';
        document.getElementById('section-grading').style.display = 'none';
        document.getElementById('section-profile').style.display = 'none';

        // 2. Resetăm clasele active din meniu
        document.querySelectorAll('.nav-link').forEach(el => el.classList.remove('active'));

        // 3. Afișăm secțiunea selectată și activăm butonul din meniu
        if(tabName === 'jobs') {
            document.getElementById('section-jobs').style.display = 'block';
            document.getElementById('nav-jobs').classList.add('active');
        } else if(tabName === 'grading') {
            document.getElementById('section-grading').style.display = 'block';
            document.getElementById('nav-grading').classList.add('active');
        } else if(tabName === 'profile') {
            document.getElementById('section-profile').style.display = 'block';
            document.getElementById('nav-profile').classList.add('active');
        }
    }
</script>

</body>
</html>