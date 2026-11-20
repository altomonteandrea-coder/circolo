<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<html>

	<head>
    <title>Login</title>
	</head>

	<body>
	    <hr>
		<h4>Login</h4> 	
		<s:form action="Login">
    	<s:textfield name="username" label="Username"/>
    	<s:password name="password" label="Password"/>
    	
    	<s:submit/>
		</s:form>
	    <hr>	
	</body>
	
</html>
