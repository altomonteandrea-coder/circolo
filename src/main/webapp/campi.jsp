<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<html>
<head>
<title>Campi e prezzi</title>
</head>
<body>
	<%@ include file="menuCircolo.jsp"%>
	<h1>Campi del circolo Faraone</h1>

	<s:if test="#session.giocatore != null">
		<p>Ciao <s:property value="#session.giocatore.nome" /></p>
	</s:if>

	<table>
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

	<div class="dove-siamo">
		<h2>Dove siamo</h2>
		<p>
			<b>Tennis &amp; Padel Club Faraone</b><br>
			Via Anita Garibaldi, Gallico Superiore (RC)
		</p>
		<a class="bottone" href="https://maps.app.goo.gl/JLSbRHNHKr7yRynY7"
			target="_blank">Come arrivare</a>
	</div>
</body>
</html>