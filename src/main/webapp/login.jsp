<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<html>
<head>
<title><s:text name="login.titolo" /></title>
</head>
<body>
	<%@ include file="menuCircolo.jsp"%>
	<h1>
		<s:text name="login.titolo" />
	</h1>

	<s:actionerror />
	<s:form action="login">
		<s:textfield name="email" key="login.email" />
		<s:password name="password" key="login.password" />
		<s:submit key="login.invia" />
	</s:form>

	<p>
		<s:text name="login.nonHaiAccount" />
		<a href="registrazioneForm.action"><s:text name="menu.registrati" /></a>
	</p>
</body>
</html>