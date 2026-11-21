<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<html>
<head>
<title>Prenota</title>
</head>
<body>
	<h1>Prenota un campo</h1>
	<p>
		Ciao
		<s:property value="#session.giocatore.nome" />
	</p>
	<s:actionerror />
	<s:form action="prenota">
		<s:select name="idCampo" label="Campo" list="campi" listKey="id"
			listValue="nome" />
		<s:textfield name="data" label="Data" type="date" />
		<s:select name="ora" label="Ora di inizio" list="orari" />
		<s:select name="durata" label="Durata"
			list="#{'60':'60 minuti', '90':'90 minuti'}" />
		<s:submit value="Prenota" />
	</s:form>
</body>
<%@ include file="menuCircolo.jsp"%>
</html>