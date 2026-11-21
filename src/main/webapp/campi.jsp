<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<html>
<head>
<title>Campi e prezzi</title>
</head>
<body>
	<%@ include file="menuCircolo.jsp"%>
	<h1>Campi del circolo Faraone</h1>
	<p>
		Ciao
		<s:property value="#session.giocatore.nome" />
	</p>
	<table border="1" cellpadding="6">
		<tr>
			<th>Campo</th>
			<th>60 minuti</th>
			<th>90 minuti</th>
		</tr>
		<s:iterator value="campi">
			<tr>
				<td><s:property value="nome" /></td>
				<td><s:property value="tariffa60" /> €</td>
				<td><s:property value="tariffa90" /> €</td>
			</tr>
		</s:iterator>
	</table>
</body>
</html>