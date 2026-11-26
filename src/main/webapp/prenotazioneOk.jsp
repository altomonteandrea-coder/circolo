<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<html>
<head>
<title>Prenotazione confermata</title>
</head>
<body>
	<%@ include file="menuCircolo.jsp"%>
	<h1>Prenotazione confermata</h1>

	<s:if test="settimane > 1">
		<p>
			Prenotazione ripetuta ogni settimana per
			<s:property value="settimane" />
			settimane, a partire da:
		</p>
	</s:if>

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

	<s:if test="!saltate.isEmpty()">
		<p>
			Attenzione: queste date non sono state prenotate (campo occupato o
			chiuso):
			<s:iterator value="saltate">
				<s:property />
			</s:iterator>
		</p>
	</s:if>

	<p>
		<a href="miePrenotazioni.action">Vai alle mie prenotazioni</a>
	</p>
</body>
</html>