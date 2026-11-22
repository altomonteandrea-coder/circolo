<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<html>
<head>
<title>Gestione campi</title>
</head>
<body>
	<%@ include file="menuCircolo.jsp"%>
	<h1>Gestione campi</h1>
	<table border="1" cellpadding="6">
		<tr>
			<th>Campo</th>
			<th>60 minuti</th>
			<th>90 minuti</th>
			<th>Stato</th>
			<th></th>
		</tr>
		<s:iterator value="campi">
			<tr>
				<td><s:property value="nome" /></td>
				<td><s:property value="tariffa60" /> €</td>
				<td><s:property value="tariffa90" /> €</td>
				<td><s:if test="attivo">aperto</s:if> <s:else>
						chiusura – <s:property value="motivoChiusura" />
						<s:if test="chiusoDal != null">dal <s:property
								value="chiusoDal" />
						</s:if>
						<s:if test="chiusoFino != null">al <s:property
								value="chiusoFino" />
						</s:if>
					</s:else></td>
				<td><s:if test="attivo">
						<a href="adminChiudiForm.action?id=<s:property value="id" />">Chiudi</a>
					</s:if> <s:else>
						<a href="adminAttivaCampo.action?id=<s:property value="id" />">Riapri</a>
					</s:else></td>
			</tr>
		</s:iterator>
	</table>
</body>
</html>