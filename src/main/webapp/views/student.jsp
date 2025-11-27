<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Student</title>
</head>
<body>
<%--============================= Hiển thị danh sách =============================--%>
<table border="1">
    <thead>
    <tr>
        <th>No</th>
        <th>Student Id</th>
        <th>Student Name</th>
        <th>Student Age</th>
        <th>Date Of Birth</th>
        <th>Email</th>
        <th>Avatar</th>
        <th>Status</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="student" items="${studentList}" varStatus="loop">
        <tr>
            <td>${(pageNumber-1)*pageSize + loop.index +1}</td>
            <td>${student.studentId}</td>
            <td>${student.studentName}</td>
            <td>${student.studentAge}</td>
            <td>${student.dateOfBirth}</td>
            <td>${student.email}</td>
            <td><img src="${student.avatar}" alt="${student.studentName}" height="50px" width="50px"></td>
            <td><c:choose>
                <c:when test="${student.status == 1}">Không hoạt động</c:when>
                <c:when test="${student.status == 2}">Đang hoạt động</c:when>
            </c:choose>
            </td>

            <td>
                    <%--============================= update =============================--%>
                <a href="${pageContext.request.contextPath}/studentController/initUpdate?studentId=${student.studentId}">Update</a>
                    <%--=============================Xóa=============================--%>
                <a href="${pageContext.request.contextPath}/studentController/delete?studentId=${student.studentId}">Delete</a>
            </td>
        </tr>
    </c:forEach>
    </tbody>

</table>
<%--============================= Phân trang =============================--%>
<div>
    <c:forEach var="i" begin="1" end="${totalPage}">
        <a href="${pageContext.request.contextPath}/studentController/findAll?pageNumber=${i}&pageSize=${pageSize}">${i}</a>
    </c:forEach>
</div>

<%--============================= Thêm mới =============================--%>
<div>
    <a href="${pageContext.request.contextPath}/studentController/initCreat">Create new Student</a>
</div>

<%--============================= Tìm kiếm =============================--%>

<form action="${pageContext.request.contextPath}/studentController/findByName" method="get">
    <input type="text" name="studentName" placeholder="Nhập tên sinh viên"/>
    <button type="submit">Tìm kiếm sinh viên</button>
</form>

<a href="${pageContext.request.contextPath}/studentController/findAll">Back</a>

</body>
</html>
