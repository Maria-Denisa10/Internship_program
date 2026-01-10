<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>

<t:pageTemplate pageTitle="Login ULBS">

    <div class="row justify-content-center">
        <div class="col-md-6 col-lg-4">

            <div class="card shadow-lg p-4 mt-5">

                <div class="card-body">

                    <h1 class="text-center mb-4 text-primary">Autentificare ULBS</h1>

                    <c:if test="${ message != null }">
                        <div class="alert alert-danger text-center" role="alert">
                                ${message}
                        </div>
                    </c:if>

                    <form action="${pageContext.request.contextPath}/Login" method="POST">
                        <div class="mb-3">
                            <label>Email:</label>
                            <input type="text" name="email" class="form-control" placeholder="Email" required>
                        </div>
                        <div class="mb-3">
                            <label>Parolă</label>
                            <input type="password" name="password"placeholder="Passoword" class="form-control" required>
                        </div>
                        <button type="submit" class="btn btn-primary w-100">Autentificare</button>
                    </form>

                </div>
            </div>

        </div>
    </div>

</t:pageTemplate>