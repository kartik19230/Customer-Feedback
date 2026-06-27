<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Feedback form</title>
</head>
<body>

<h1>Add Feedback</h1>

<form:form action="addFeedback" method="post" modelAttribute="feedbackDTO">
	<form:textarea path="feedback" rows="15" cols="18"/>
	<form:errors path="feedback" cssClass="error"></form:errors>
	
	<button type="submit">Submit</button>
</form:form>

</body>
</html>