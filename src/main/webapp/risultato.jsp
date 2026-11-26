<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<html>
<head>
<title>Risultato della partita</title>
</head>
<body>
	<%@ include file="menuCircolo.jsp"%>
	<h1>Risultato della partita</h1>

	<p>
		<s:property value="prenotazione.campo.nome" />
		,
		<s:property value="prenotazione.data" />
		alle
		<s:property value="prenotazione.oraInizio" />
	</p>

	<s:actionerror />
	<s:form action="risultato">
		<s:hidden name="id" />
		<s:textfield name="punteggio" label="Punteggio (es. 6-4 3-6 7-5)" />
		<s:submit value="Salva" />
	</s:form>
</body>
</html>