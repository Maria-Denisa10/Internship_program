<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<t:pageTemplate pageTitle="My Account">
    <div class="container mt-5">
        <div class="card shadow mx-auto" style="max-width: 700px;">
            <div class="card-header bg-primary text-white d-flex justify-content-between align-items-center">
                <h3 class="mb-0"><i class="fas fa-user-circle"></i> Profilul Meu</h3>
                    <%-- Butonul de Edit care activează formularul --%>
                <button class="btn btn-light btn-sm" onclick="toggleEdit()">
                    <i class="fas fa-edit"></i> Editează
                </button>
            </div>

            <div class="card-body">
                    <%-- Mesaj de succes --%>
                <c:if test="${param.success == 'true'}">
                    <div class="alert alert-success alert-dismissible fade show">
                        Datele au fost salvate cu succes!
                        <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                    </div>
                </c:if>

                    <%-- 1. SECȚIUNE VIZUALIZARE (Apare prima dată) --%>
                <div id="viewSection">

                    <!-- POZA DE PROFIL -->
                    <div class="text-center mb-4">
                        <img
                                src="${pageContext.request.contextPath}/ProfileImageServlet"
                                alt="Poză de profil"
                                style="width:150px;height:150px;object-fit:cover;border-radius:50%;border:3px solid #0d6efd;"
                        />
                        <div class="small text-muted mt-2">Poză de profil</div>
                    </div>

                    <div class="row mb-3">
                        <div class="col-sm-4 text-muted fw-bold">Utilizator:</div>
                        <div class="col-sm-8">${user.username}</div>
                    </div>
                    <div class="row mb-3">
                        <div class="col-sm-4 text-muted fw-bold">Email:</div>
                        <div class="col-sm-8">${user.email}</div>
                    </div>
                    <div class="row mt-3">
                        <div class="col-6"><strong>Medie An I:</strong> ${user.medieAn1}</div>
                        <div class="col-6"><strong>Medie An II:</strong> ${user.medieAn2}</div>
                        <div class="col-6"><strong>Medie An III:</strong> ${user.medieAn3}</div>
                        <div class="col-6"><strong>Medie An IV:</strong> ${user.medieAn4}</div>
                    </div>
                    <div class="row mb-3">
                        <div class="col-sm-4 text-muted fw-bold">Descriere:</div>
                        <div class="col-sm-8">
                            <p class="border p-2 bg-light rounded">
                                <c:out value="${not empty user.description ? user.description : 'Nu ai adăugat o descriere încă.'}" />
                            </p>
                        </div>
                    </div>
                    <div class="row mb-3">
                        <div class="col-sm-4 text-muted fw-bold">CV Practică:</div>
                        <div class="col-sm-8">
                            <c:choose>
                                <c:when test="${not empty user.cvFileName}">
                                    <a href="${pageContext.request.contextPath}/uploads/${user.cvFileName}"
                                       target="_blank" class="btn btn-outline-danger btn-sm">
                                        <i class="fas fa-file-pdf"></i> Vezi/Descarcă CV
                                    </a>
                                </c:when>
                                <c:otherwise>
                                    <span class="text-danger small">Niciun CV încărcat.</span>
                                </c:otherwise>
                            </c:choose>
                        </div>
                    </div>
                </div>

                    <%-- 2. SECȚIUNE EDITARE (Ascunsă implicit) --%>
                <div id="editSection" style="display: none;">

                    <!-- UPLOAD POZĂ DE PROFIL -->
                    <form action="${pageContext.request.contextPath}/ProfileImageServlet"
                          method="POST"
                          enctype="multipart/form-data"
                          class="mb-4">

                        <div class="mb-3">
                            <label class="form-label fw-bold">Poză de profil:</label>
                            <input type="file"
                                   name="profileImage"
                                   class="form-control"
                                   accept="image/png, image/jpeg, image/webp"
                                   required>
                            <div class="form-text">Formate acceptate: JPG, PNG, WebP (max 5MB)</div>
                        </div>

                        <div class="d-grid gap-2 d-md-flex justify-content-md-end">
                            <button type="submit" class="btn btn-primary">
                                <i class="fas fa-image"></i> Salvează poza
                            </button>
                        </div>
                    </form>

                    <form action="${pageContext.request.contextPath}/AccountServlet" method="POST" enctype="multipart/form-data">

                        <div class="mb-3">
                            <label class="form-label fw-bold">Modifică Descrierea:</label>
                            <textarea name="description" class="form-control" rows="4">${user.description}</textarea>
                        </div>
                        <div class="mb-3">
                            <label class="form-label fw-bold">Încarcă un CV nou (PDF):</label>
                            <input type="file" name="cvFile" class="form-control" accept=".pdf">
                        </div>
                        <div class="d-grid gap-2 d-md-flex justify-content-md-end">
                            <button type="button" class="btn btn-secondary me-md-2" onclick="toggleEdit()">Anulează</button>
                            <button type="submit" class="btn btn-success">Salvează Modificările</button>
                        </div>
                    </form>
                </div>

                <hr>
                <div class="text-center">
                    <a href="${pageContext.request.contextPath}/JobServlet" class="text-decoration-none">
                        <i class="fas fa-arrow-left"></i> Inapoi la Dashboard
                    </a>
                </div>
            </div>
        </div>
    </div>

    <%-- JavaScript pentru comutare între vizualizare și editare --%>
    <script>
        function toggleEdit() {
            var view = document.getElementById('viewSection');
            var edit = document.getElementById('editSection');
            if (view.style.display === "none") {
                view.style.display = "block";
                edit.style.display = "none";
            } else {
                view.style.display = "none";
                edit.style.display = "block";
            }
        }
    </script>
</t:pageTemplate>
