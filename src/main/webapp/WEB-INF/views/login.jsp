<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Login</title>
</head>
<style>
    .error{
        color: red;
    }
</style>
<body>
    <h1>Login Page</h1>
<form:form method="post" action="${pageContext.request.contextPath}/Controller/check" modelAttribute="users">
    <form:label path="name"/>
    <form:input path="name"/>
    <form:errors path="name" cssClass="error"/><br/>
    <form:label path="password"/>
    <form:input path="password"/>
    <form:errors path="password" cssClass="error"/><br/>
    <form:label path="email"/>
    <form:input path="email"/>
    <form:errors path="email" cssClass="error"/><br/>
    <form:label path="avartar">Choice Image</form:label>
    <input type="file" id="avartar" name="avartar"/><br>
<input type="submit" value="Login">
</form:form>
<a href="<%=request.getContextPath()%>/Controller/initCreate">Dang ky</a>


</body>
</html>
