<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<html>
<head>
    <title>User Feedback Form</title>
</head>
<body>

<h2>Feedback</h2>
    
    <a href="/user/add">Add feedback</a>
    
    <a href="/user/edit">Edit feedback</a>
    
    <br><br>
    
    <c:forEach items="${feedback.content}" var="item">
		<span>Feedback : </span>
		<span>${item.feedback}</span>

		<hr>
	</c:forEach>
    
    <div>
		    
    </div>
    
    
    
</body>
</html>
