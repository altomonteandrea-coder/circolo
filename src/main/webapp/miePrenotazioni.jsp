<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<html>
<head>
<title>Le mie prenotazioni</title>
</head>
<body>
	<h1>Le mie prenotazioni</h1>
	<p>
		Ciao
		<s:property value="#session.giocatore.nome" />
	</p>
	<table border="1" cellpadding="6">
		<tr>
			<th>Data</th>
			<th>Ora</th>
			<th>Durata</th>
			<th>Campo</th>
			<th>Prezzo</th>
			<th></th>
		</tr>
		<s:iterator value="prenotazioni">
			<tr>
				<td><s:property value="data" /></td>
				<td><s:property value="oraInizio" /></td>
				<td><s:property value="durata" /> min</td>
				<td><s:property value="campo.nome" /></td>
				<td><s:property value="prezzo" /> €</td>
				<td><a href="disdici.action?id=<s:property value="id" />">Disdici</a></td>
			</tr>
		</s:iterator>
	</table>
	<p>
		<a href="prenotaForm.action">Nuova prenotazione</a>
	</p>
</body>
</html>