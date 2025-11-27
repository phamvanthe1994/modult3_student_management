<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Update Student</title>
    <style>
        .error {
            color: red;
        }
    </style>
</head>
<body>
<h2>Update Student</h2>

<form:form modelAttribute="studentUpdateDTO" action="${pageContext.request.contextPath}/studentController/update"
           method="post" enctype="multipart/form-data">

    <form:label path="studentId">Student ID</form:label>
    <form:input path="studentId" readonly="true"/> <br/>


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
    <input type="submit" value="Update Student"/>
</form:form>
</body>
</html>
