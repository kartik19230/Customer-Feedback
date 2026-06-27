<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Customer Feedback</title>

<style >
.error{
	color: red;
	font-family: 14px;
}

</style>
</head>
<body>
	<h1>Register</h1>
	<form:form action="register" method="POST"
		modelAttribute="registerDTO">
		<div>
			<label for="name">Name:</label>
			<form:input path="username"/>
			<form:errors path="username" cssClass="error"/>
		</div>
		<br>
		<div>
			<label for="email">Email:</label>
			<form:input path="email" />
			<form:errors path="email" cssClass="error"/>
		</div>
		<br>
		<div>
			<label for="password">Password:</label>
			<form:password path="password" />
			<form:errors path="password" cssClass="error"/>
		</div>
		<br>
		<button type="submit">Submit</button>
		<a href="loginIfRegister">login</a>
	</form:form>
</body>
</html>