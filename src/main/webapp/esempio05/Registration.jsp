<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<html>

<head>
<title>Registration</title>
</head>

<body>
	<hr>
	<h4>Registrazione</h4>

	<hr>
	<s:actionerror/>
	<s:form action="Register">
		<s:textfield name="user.name" label="Nome (reale)" />
		<s:textfield name="user.username" label="Username" />
		<s:password name="user.password" label="Password" />
		<s:textfield name="user.email" label="E-mail" />
		<s:submit />
	</s:form>
	<hr>
</body>

</html>
