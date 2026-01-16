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
    .pdf-icon {
    color: #dc3545;
    font-size: 2rem;
    }
    </style>

    <div class="container mt-4">
    <div class="row">
    <div class="col-lg-4">
    <div class="card shadow-sm mb-4">
    <div class="profile-header"></div>
    <div class="card-body text-center">
    <div class="profile-img-container mb-3">
    <c:choose>
        <c:when test="${not empty user.photoFileName}">
            <img id="profilePreview" src="${pageContext.request.contextPath}/uploads/${user.photoFileName}"
                 class="rounded-circle profile-img shadow">
        </c:when>
        <c:otherwise>
            <div id="profileIcon" class="rounded-circle profile-img shadow d-inline-flex align-items-center justify-content-center bg-light text-primary">
                <i class="fas fa-building fa-3x"></i>
            </div>
            <img id="profilePreview" src="#" class="rounded-circle profile-img shadow d-none">
        </c:otherwise>
    </c:choose>
    </div>

    <h4 class="fw-bold mb-1">
    ${not empty user.nume ? user.nume : 'Nume Companie'}
    </h4>
    <p class="text-muted mb-3">${user.email}</p>

    <c:if test="${not empty user.cvFileName}">
        <div class="mt-3 mb-3">
            <a href="${pageContext.request.contextPath}/uploads/${user.cvFileName}" target="_blank" class="btn btn-outline-danger btn-sm">
                <i class="fas fa-file-pdf me-2"></i>Descarcă Prezentarea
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

    <form action="${pageContext.request.contextPath}/MyAccount" method="POST" enctype="multipart/form-data">

    <div class="mb-4">
    <label class="form-label fw-