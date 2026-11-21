<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<html>
<head>
<title>Prenotazione confermata</title>
</head>
<body>
	<h1>Prenotazione confermata</h1>
	<p>
		<s:property value="prenotazione.campo.nome" />
		,
		<s:property value="prenotazione.data" />
		alle
		<s:property value="prenotazione.oraInizio" />
		,
		<s:property value="prenotazione.durata" />
		minuti:
		<s:property value="prenotazione.prezzo" />
		€
	</p>
	<p>
		<a href="campi.action">Torna ai campi</a>
	</p>
</body>
<%@ include file="menuCircolo.jsp"%>
</html>