<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<html>

	<head>
    <title><s:text name="title.registration" /></title>
	</head>

	<body>
	    <hr>
		<h4><s:text name="title.registration" /></h4> 	
		<s:form action="Register">
    	<s:textfield name="user.name" key="label.user.name"/>
    	<s:textfield name="user.username" key="label.user.username"/>
    	<s:password name="user.password" key="label.user.password"/>
    	
    	<s:submit/>
		</s:form>
	    <hr>	
	</body>
	
</html>
