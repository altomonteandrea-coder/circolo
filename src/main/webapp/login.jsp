<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<html>
<head>
<title>Accedi</title>
</head>
<body>
	<%@ include file="menuCircolo.jsp"%>
	<h1>Accedi al circolo Faraone</h1>

	<s:actionerror />
	<s:form action="login">
		<s:textfield name="email" label="Email" />
		<s:password name="password" label="Password" />
		<s:submit value="Accedi" />
	</s:form>

	<p>Non hai un account? <a href="registrazioneForm.action">Registrati</a></p>
</body>
</html>