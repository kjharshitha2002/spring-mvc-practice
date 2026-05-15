<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h2>Student Registration Form</h2>

	<form:form action="saveStudent" method="post" modelAttribute="student">

    Student ID:
    <form:input path="id" />
		<span style="color: red">${idError}</span>
		<br>
		<br>

    Name:
    <form:input path="name" />
		<span style="color: red">${nameError}</span>
		<br>
		<br>

    Course:
    <form:input path="course" />
		<span style="color: red">${courseError}</span>
		<br>
		<br>

		<input type="submit" value="Submit" />

	</form:form>


</body>
</html>