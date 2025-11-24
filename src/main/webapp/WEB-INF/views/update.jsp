<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%--
  Created by IntelliJ IDEA.
  User: Phu
  Date: 2025/11/24
  Time: 3:18
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<style>
    .error{
        color: red;
    }
</style>
<head>
    <title>Update</title>
</head>
<body>
    <form:form method="post" action="${pageContext.request.contextPath}/Controller/update" modelAttribute="user">
        <form:label path="id" readonly="true"/>
        <form:input path="id" />
        <form:errors cssClass="error" path="id"/>
        <form:label path="name"/>
        <form:input path="name" />
        <form:errors cssClass="error" path="name"/>
        <form:label path="password"/>
        <form:input path="password"/>
        <form:errors cssClass="error" path="password"/>
        <form:label path="email"/>
        <form:input path="email"/>
        <form:errors cssClass="error" path="email"/>
        <form:label path="avartar"/>
        <form:input path="avartar"/>
        <form:errors cssClass="error" path="avartar"/>
        <input type="submit" value="Submit">
    </form:form>
</body>
</html>
