<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>

<t:pageTemplate pageTitle="My Account - Companie">
    <style>
        .profile-header { background: linear-gradient(135deg, #0f172a 0%, #1e40af 100%); height: 120px; border-radius: 15px 15px 0 0; }
        .profile-img-container { margin-top: -60px; position: relative; }
        .profile-img { width: 130px; height: 130px; object-fit: cover; border: 5px solid #fff; background-color: #fff; }
        .card { border: none; border-radius: 15px; }
        .btn-save { background-color: #1e40af; border: none; padding: 10px 25px; transition: all 0.3s; color: white; }
        .btn-save:hover { background-color: #1e3a8a; transform: translateY(-2px); color: white; }
    </style>

    <div class="container mt-4">
        <div class="row">

            <div class="col-lg-4">
                <div class="card shadow-sm mb-4">
                    <div class="profile-header"></div>
                    <div class="card-body text-center">

                        <div class="profile-img-container mb-3">
                            <c:choose>
                                <c:when test="${not empty user.cvFileName}">
                                    <img id="profilePreview"
                                         src="${pageContext.request.contextPath}/uploads/${user.cvFileName}"
                                         class="rounded-circle profile-img shadow"
                                         alt="Logo companie">
                                </c:when>
                                <c:otherwise>
                                    <div id="profileIcon"
                                         class="rounded-circle profile-img shadow d-inline-flex align-items-center justify-content-center bg-light text-primary">
                                        <i class="fas fa-building fa-3x"></i>
                                    </div>
                                    <img id="profilePreview" src="#" class="rounded-circle profile-img shadow d-none" alt="Preview">
                                </c:otherwise>
                            </c:choose>
                        </div>

                        <h4 class="fw-bold mb-1">
                                ${not empty user.username ? user.username : 'Companie'}
                        </h4>


                        <p class="text-muted mb-3">${user.email}</p>

                        <hr>
                        <div class="text-start px-3">
                            <p class="small text-muted mb-1"><i class="fas fa-briefcase me-2"></i>Cont Companie</p>
                            <p class="small text-muted mb-0"><i class="fas fa-check-circle me-2"></i>Cont Verificat</p>
                        </div>

                    </div>
                </div>
            </div>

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

                        <c:if test="${param.error != null}">
                            <div class="alert alert-danger border-0 shadow-sm mb-4">
                                <i class="fas fa-exclamation-triangle me-2"></i> Eroare la salvare.
                            </div>
                        </c:if>

                        <c:if test="${param.invalidImage != null}">
                            <div class="alert alert-warning border-0 shadow-sm mb-4">
                                <i class="fas fa-exclamation-circle me-2"></i> Se acceptă doar fișiere imagine (PNG/JPG/WEBP/GIF).
                            </div>
                        </c:if>

                        <form action="${pageContext.request.contextPath}/MyAccountCompany"
                              method="POST"
                              enctype="multipart/form-data">

                            <div class="mb-4">
                                <label class="form-label fw-bold">Descriere companie</label>
                                <textarea name="description" class="form-control" rows="8"
                                          placeholder="Descrieți activitatea companiei...">${not empty user.description ? user.description : 'Introduceți o descriere profesională aici.'}</textarea>
                                <div class="form-text">Acest text va fi vizibil studenților în secțiunea de detalii.</div>
                            </div>

                            <div class="mb-4">
                                <label class="form-label fw-bold">Logo / Imagine companie</label>
                                <div class="input-group">
                                    <input type="file" id="imageInput" name="profileImage" class="form-control" accept="image/*">
                                    <label class="input-group-text"><i class="fas fa-upload"></i></label>
                                </div>
                                <small class="text-muted">Recomandat: format pătrat (1:1), max 10MB.</small>
                            </div>

                            <div class="d-flex justify-content-end border-top pt-3">
                                <button type="submit" class="btn btn-save shadow-sm">
                                    <i class="fas fa-save me-2"></i>Salvează Profilul
                                </button>
                            </div>

                        </form>

                    </div>
                </div>
            </div>

        </div>
    </div>

    <script>
        const imageInput = document.getElementById('imageInput');
        const profilePreview = document.getElementById('profilePreview');
        const profileIcon = document.getElementById('profileIcon');

        if (imageInput) {
            imageInput.onchange = () => {
                const file = imageInput.files && imageInput.files[0];
                if (!file) return;

                if (profileIcon) profileIcon.classList.add('d-none');
                profilePreview.classList.remove('d-none');
                profilePreview.src = URL.createObjectURL(file);
            };
        }
    </script>

</t:pageTemplate>
