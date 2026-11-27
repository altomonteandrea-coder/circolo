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
		<s:textfield name="nome" label="Nome" requiredLabel="true" />
		<s:textfield name="cognome" label="Cognome" requiredLabel="true" />
		<s:textfield name="email" label="Email" requiredLabel="true" />
		<s:password name="password" label="Password" requiredLabel="true" />
		<s:textfield name="telefono" label="Telefono" requiredLabel="true" />
		<s:submit value="Registrati" />
	</s:form>

	<p class="nota-piccola">I campi con * sono obbligatori.</p>
	<p>
		Hai già un account? <a href="loginForm.action">Accedi</a>
	</p>
</body>
</html>