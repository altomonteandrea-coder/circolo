<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<html>
<head>
<title>Tutte le prenotazioni</title>
</head>
<body>
	<%@ include file="menuCircolo.jsp"%>
	<h1>Tutte le prenotazioni</h1>
	<table border="1" cellpadding="6">
		<tr>
			<th>Data</th>
			<th>Ora</th>
			<th>Durata</th>
			<th>Campo</th>
			<th>Intestata a</th>
			<th>Prezzo</th>
			<th>Avviso</th>
			<th></th>
		</tr>
		<s:iterator value="prenotazioni">
			<tr>
				<td><s:property value="data" /></td>
				<td><s:property value="oraInizio" /></td>
				<td><s:property value="durata" /> min</td>
				<td><s:property value="campo.nome" /></td>
				<td><s:property value="intestatario()" /></td>
				<td><s:property value="prezzo" /> €</td>
				<td><s:if test="inConflitto()">
						<b>Campo chiuso: avvisare al <s:property
								value="telefonoContatto()" /></b>
					</s:if></td>
				<td><a href="prenotaForm.action?id=<s:property value="id" />">Modifica</a>
					| <a href="adminElimina.action?id=<s:property value="id" />">Elimina</a>
				</td>
			</tr>
		</s:iterator>
	</table>
</body>
</html>