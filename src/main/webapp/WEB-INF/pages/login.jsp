<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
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

                    <form class="form-signin"  method="POST" action="j_security_check">

                        <div class="form-group mb-3">
                            <label for="username" class="sr-only">Nume Utilizator</label>
                            <input type="text"  id="username" name="j_username" class="form-control"
                                   placeholder="Nume Utilizator" required autofocus/>
                        </div>

                        <div class="form-group mb-4">
                            <label for="password" class="sr-only">Parolă</label>
                            <input type="password" id="password" name="j_password" class="form-control"
                                   placeholder="Parolă" required/>
                        </div>

                        <button class="btn btn-lg btn-primary w-100" type="submit">
                            Logare
                        </button>
                    </form>

                </div>
            </div>

        </div>
    </div>

</t:pageTemplate>