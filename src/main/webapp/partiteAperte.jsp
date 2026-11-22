<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<html>
<head>
<title>Partite aperte padel</title>
</head>
<body>
	<%@ include file="menuCircolo.jsp"%>
	<h2>Partite aperte padel</h2>

	<s:if test="partite.isEmpty()">
		<p>Nessuna partita aperta al momento.</p>
	</s:if>
	<s:else>
		<table border="1">
			<tr>
				<th>Data</th>
				<th>Ora</th>
				<th>Organizzatore</th>
				<th>Partecipanti</th>
				<th>Mancano</th>
				<th></th>
			</tr>
			<s:iterator value="partite">
				<tr>
					<td><s:property value="data" /></td>
					<td><s:property value="oraInizio" /></td>
					<td><s:property value="intestatario()" /></td>
					<td><s:iterator value="partecipanti">
							<s:property value="nome" />
						</s:iterator></td>
					<td><s:property value="postiLiberi" /></td>
					<td><a href="partecipa.action?id=<s:property value='id'/>">Partecipo</a></td>
				</tr>
			</s:iterator>
		</table>
	</s:else>
</body>
</html>