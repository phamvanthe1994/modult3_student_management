<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>New Student</title>
    <style>
        .error {
            color: red;
        }
    </style>
</head>
<body>
<h2>Create New Student</h2>

<form:form modelAttribute="studentDTO" action="${pageContext.request.contextPath}/studentController/create"
           method="post" enctype="multipart/form-data">

    <form:label path="studentName">Student Name</form:label>
    <form:input path="studentName"/>
    <form:errors path="studentName" cssClass="error"/> <br/>

    <form:label path="studentAge">Student Age</form:label>
    <form:input path="studentAge"/>
    <form:errors path="studentAge" cssClass="error"/> <br/>

    <form:label path="dateOfBirth">Date Of Birth</form:label>
    <form:input path="dateOfBirth" type="date"/>
    <form:errors path="dateOfBirth" cssClass="error"/> <br/>


    <form:label path="email">Email</form:label>
    <form:input path="email"/>
    <form:errors path="email" cssClass="error"/> <br/>

    <form:label path="avatarImageFile">Avatar</form:label>
    <form:input path="avatarImageFile" type="file"/>
    <form:errors path="avatarImageFile" cssClass="error"/> <br/>

    <form:label path="status">Status</form:label>
    <form:select path="status">
        <form:option value="1">Không hoạt động</form:option>
        <form:option value="2">Đang hoạt động</form:option>
    </form:select> <br/>

    <br/>
    <br/>
    <input type="submit" value="Create New Student"/>
</form:form>

</body>
</html>
