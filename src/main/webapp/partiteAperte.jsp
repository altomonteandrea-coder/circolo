<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<html>
<head>
<title>Partite aperte</title>
</head>
<body>
	<%@ include file="menuCircolo.jsp"%>
	<h1>Partite aperte</h1>

	<s:if test="avviso != null">
		<p class="avviso">
			<s:property value="avviso" />
		</p>
	</s:if>

	<s:if test="nessunaPartita">
		<p>Nessuna partita aperta al momento.</p>
	</s:if>
	<s:else>
		<table border="1">
			<tr>
				<th>Data</th>
				<th>Ora</th>
				<th>Campo</th>
				<th>Organizzatore</th>
				<th>Partecipanti</th>
				<th>Mancano</th>
				<th>Azioni</th>
			</tr>
			<s:iterator value="partite">
				<tr>
					<td><s:property value="dataItaliana" /></td>
					<td><s:property value="oraInizio" /></td>
					<td><s:property value="campo.nome" /></td>
					<td><s:property value="intestatario()" /></td>
					<td><s:iterator value="partecipanti">
							<s:property value="nome" />
						</s:iterator> <s:if test="ospitiPartita != null">
							<s:property value="ospitiPartita" /> (ospiti)
						</s:if></td>
					<td><s:property value="postiLiberi" /></td>
					<td>
						<%-- il gestore e l'organizzatore di questa partita possono aggiungere altri --%>
						<s:if
							test="#session.admin != null || (#session.giocatore != null && organizzatore != null && organizzatore.id == #session.giocatore.id)">
							<form action="partecipa.action">
								<input type="hidden" name="id" value="<s:property value='id'/>">
								<s:select name="idGiocatore" list="giocatori" listKey="id"
									listValue="nome + ' ' + cognome" headerKey="0"
									headerValue="Ospite (scrivi il nome)" theme="simple" />
								<input type="text" name="nomeOspite" placeholder="Nome ospite">
								<input type="submit" value="Aggiungi">
							</form>
						</s:if> <s:else>
							<a href="partecipa.action?id=<s:property value='id'/>">Partecipo</a>
						</s:else>
					</td>
				</tr>
			</s:iterator>
		</table>
	</s:else>
</body>
</html>