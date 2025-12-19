<%@tag description="Page Template with common header, footer, and structure" pageEncoding="UTF-8" %>
<%@taglib prefix="c" uri="jakarta.tags.core" %>

<%@attribute name="pageTitle" required="true" type="java.lang.String" %>

<%-- Adaugă Navbar-ul (menu.jsp) care conține logo-ul și navigarea --%>
<jsp:include page="/WEB-INF/pages/menu.jsp"/>

<!doctype html>
<html lang="ro" class="h-100">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <meta name="description" content="Aplicație Web ULBS">
    <title>${pageTitle}</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
    <style>

        body {
            padding-top: 60px;
            display: flex;
            flex-direction: column;
            min-height: 100vh;
            background-color: #f8f9fa;
        }
        main {
            flex-grow: 1;
        }
        .footer {
            margin-top: auto;
        }
    </style>
</head>


<body class="d-flex flex-column h-100">

<main class="container">
    <jsp:doBody/>

</main>


<footer class="footer mt-auto py-3" style="background-color: #0B2F63 !important;">
    <div class="container">
        <jsp:include page="/WEB-INF/pages/footer.jsp" />
    </div>
</footer>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"
        integrity="sha384-YvpcrYf0tY3lHB60NNkmXc5s9fDVZLESaAA55NDzOxhy9GkcIdslK1eN7N6jIeHz" crossorigin="anonymous"></script>

</body>
</html>