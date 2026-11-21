<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<html>
<head>
<title>Registrati</title>
</head>
<body>
	<%@ include file="menuCircolo.jsp"%>
	<h1>Registrati al circolo Faraone</h1>
	<s:actionerror />
	<s:form action="registrazione">
		<s:textfield name="nome" label="Nome" />
		<s:textfield name="cognome" label="Cognome" />
		<s:textfield name="email" label="Email" />
		<s:password name="password" label="Password" />
		<s:textfield name="telefono" label="Telefono" />
		<s:submit value="Registrati" />
	</s:form>
</body>
</html>