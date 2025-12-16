<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<%
    String loginUrl = request.getContextPath() + "/Login";
    response.sendRedirect(loginUrl);
%>