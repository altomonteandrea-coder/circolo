<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<html>
<head>
<title><s:text name="registrazione.titolo" /></title>
</head>
<body>
	<%@ include file="menuCircolo.jsp"%>
	<h1>
		<s:text name="registrazione.titolo" />
	</h1>
	<s:actionerror />
	<s:form action="registrazione">
		<s:textfield name="nome" key="registrazione.nome" requiredLabel="true" />
		<s:textfield name="cognome" key="registrazione.cognome"
			requiredLabel="true" />
		<s:textfield name="email" key="registrazione.email"
			requiredLabel="true" />
		<s:password name="password" key="registrazione.password"
			requiredLabel="true" />
		<s:textfield name="telefono" key="registrazione.telefono"
			requiredLabel="true" />
		<s:submit key="registrazione.invia" />
	</s:form>

	<p class="nota-piccola">
		<s:text name="registrazione.obbligatori" />
	</p>
	<p>
		<s:text name="registrazione.haiAccount" />
		<a href="loginForm.action"><s:text name="menu.accedi" /></a>
	</p>
</body>
</html>