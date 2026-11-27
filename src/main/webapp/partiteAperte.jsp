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
				<%-- per ogni partita: il suo id e se chi guarda può gestirla (gestore o organizzatore) --%>
				<s:set var="idPartita" value="id" />
				<s:set var="gestisce"
					value="#session.admin != null || (#session.giocatore != null && organizzatore != null && organizzatore.id == #session.giocatore.id)" />
				<tr>
					<td><s:property value="dataItaliana" /></td>
					<td><s:property value="oraInizio" /></td>
					<td><s:property value="campo.nome" /></td>
					<td><s:property value="intestatario()" /></td>
					<td><s:iterator value="partecipanti">
							<span class="partecipante"><s:property value="nome" /> <s:if
									test="#gestisce">
									<a class="togli" title="Togli dalla partita"
										href="rimuoviPartecipante.action?id=<s:property value='#idPartita'/>&idGiocatore=<s:property value='id'/>"
										onclick="return confirm('Togliere questo giocatore dalla partita?')">&times;</a>
								</s:if></span>
						</s:iterator> <s:if test="ospitiPartita != null">
							<span class="partecipante"><s:property
									value="ospitiPartita" /> (ospiti) <s:if test="#gestisce">
									<a class="togli" title="Togli gli ospiti"
										href="rimuoviPartecipante.action?id=<s:property value='#idPartita'/>&idGiocatore=0"
										onclick="return confirm('Togliere tutti gli ospiti da questa partita?')">&times;</a>
								</s:if></span>
						</s:if></td>
					<td><s:property value="postiLiberi" /></td>
					<td><s:if test="#gestisce">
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
						</s:else></td>
				</tr>
			</s:iterator>
		</table>
	</s:else>
</body>
</html>