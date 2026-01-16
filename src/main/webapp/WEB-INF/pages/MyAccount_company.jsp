<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>

<t:pageTemplate pageTitle="My Account - Companie">
    <style>
        .profile-header {
            background: linear-gradient(135deg, #0f172a 0%, #1e40af 100%);
            height: 120px;
            border-radius: 15px 15px 0 0;
        }
        .profile-img-container {
            margin-top: -60px;
            position: relative;
        }
        .profile-img {
            width: 130px;
            height: 130px;
            object-fit: cover;
            border: 5px solid #fff;
            background-color: #fff;
        }
        .card {
            border: none;
            border-radius: 15px;
        }
        .btn-save {
            background-color: #1e40af;
            border: none;
            padding: 10px 25px;
            transition: all 0.3s;
            color: white;
        }
        .btn-save:hover {
            background-color: #1e3a8a;
            transform: translateY(-2px);
            color: white;
        }
    </style>

    <div class="container mt-4">
        <div class="row">

            <!-- LEFT CARD -->
            <div class="col-lg-4">
                <div class="card shadow-sm mb-4">
                    <div class="profile-header"></div>

                    <div class="card-body text-center">
                        <div class="profile-img-container mb-3">
                            <c:choose>
                                <c:when test="${not empty user.photoFileName}">
                                    <img id="profilePreview"
                                         src="${pageContext.request.contextPath}/FileDownloadServlet?fileName=${user.photoFileName}"
                                         class="rounded-circle profile-img shadow"
                                         alt="Logo companie">
                                </c:when>
                                <c:otherwise>
                                    <div id="profileIcon"
                                         class="rounded-circle profile-img shadow d-inline-flex align-items-center justify-content-center bg-light text-primary">
                                        <i class="fas fa-building fa-3x"></i>
                                    </div>
                                    <img id="profilePreview" src="#"
                                         class="rounded-circle profile-img shadow d-none"
                                         alt="Preview">
                                </c:otherwise>
                            </c:choose>
                        </div>

                        <h4 class="fw-bold mb-1">${not empty user.nume ? user.nume : 'Nume Companie'}</h4>
                        <p class="text-muted mb-3">${user.email}</p>

                        <c:if test="${not empty user.cvFileName}">
                            <div class="mt-3 mb-3">
                                <a href="${pageContext.request.contextPath}/FileDownloadServlet?fileName=${user.cvFileName}"
                                   target="_blank"
                                   class="btn btn-outline-danger btn-sm">
                                    <i class="fas fa-file-pdf me-2"></i>Descarcă Prezentarea (PDF)
                                </a>
                            </div>
                        </c:if>

                        <hr>
                        <div class="text-start px-3">
                            <p class="small text-muted mb-1"><i class="fas fa-briefcase me-2"></i>Partener Practică</p>
                            <p class="small text-muted mb-0"><i class="fas fa-check-circle me-2"></i>Cont Verificat</p>
                        </div>
                    </div>
                </div>
            </div>

            <!-- RIGHT CARD -->
            <div class="col-lg-8">
                <div class="card shadow-sm">
                    <div class="card-header bg-white py-3">
                        <h5 class="mb-0 fw-bold text-dark">Setări Profil Companie</h5>
                    </div>

                    <div class="card-body p-4">
                        <c:if test="${param.success != null}">
                            <div class="alert alert-success border-0 shadow-sm mb-4">
                                <i class="fas fa-check-circle me-2"></i> Profilul a fost actualizat cu succes!
                            </div>
                        </c:if>

                        <!-- IMPORTANT: Compania trimite la AccountServlet (NU MyAccount) -->
                        <form action="${pageContext.request.contextPath}/AccountServlet"
                              method="POST"
                              enctype="multipart/form-data">

                            <!-- DESCRIERE -->
                            <div class="mb-4">
                                <label class="form-label fw-bold">Descriere companie</label>
                                <textarea class="form-control" name="description" rows="4"
                                          placeholder="Scrie o descriere scurtă...">${user.description}</textarea>
                            </div>

                            <!-- (opțional) medii - le păstrez doar dacă chiar le ai în DTO -->
                            <div class="row">
                                <div class="col-md-6 mb-3">
                                    <label class="form-label fw-bold">Medie An 1</label>
                                    <input type="text" class="form-control" name="medieAn1" value="${user.medieAn1}">
                                </div>
                                <div class="col-md-6 mb-3">
                                    <label class="form-label fw-bold">Medie An 2</label>
                                    <input type="text" class="form-control" name="medieAn2" value="${user.medieAn2}">
                                </div>
                                <div class="col-md-6 mb-3">
                                    <label class="form-label fw-bold">Medie An 3</label>
                                    <input type="text" class="form-control" name="medieAn3" value="${user.medieAn3}">
                                </div>
                                <div class="col-md-6 mb-3">
                                    <label class="form-label fw-bold">Medie An 4</label>
                                    <input type="text" class="form-control" name="medieAn4" value="${user.medieAn4}">
                                </div>
                            </div>

                            <!-- UPLOAD PDF -->
                            <div class="mb-4">
                                <label class="form-label fw-bold">Încarcă prezentarea companiei (PDF)</label>
                                <input type="file" class="form-control" name="cvFile" accept="application/pdf">
                                <div class="form-text">Max 5MB, doar PDF.</div>
                            </div>

                            <!-- UPLOAD LOGO/POZA -->
                            <div class="mb-4">
                                <label class="form-label fw-bold">Logo / Poză companie</label>
                                <input type="file" class="form-control" name="photoFile" accept="image/*" onchange="previewCompanyPhoto(event)">
                                <div class="form-text">Max 5MB.</div>
                            </div>

                            <div class="d-flex justify-content-end">
                                <button type="submit" class="btn btn-save">
                                    <i class="fas fa-save me-2"></i>Salvează
                                </button>
                            </div>

                        </form>
                    </div>
                </div>
            </div>

        </div>
    </div>

    <script>
        function previewCompanyPhoto(event) {
            const file = event.target.files && event.target.files[0];
            if (!file) return;

            const preview = document.getElementById('profilePreview');
            const icon = document.getElementById('profileIcon');

            preview.src = URL.createObjectURL(file);
            preview.classList.remove('d-none');
            if (icon) icon.classList.add('d-none');
        }
    </script>
</t:pageTemplate>