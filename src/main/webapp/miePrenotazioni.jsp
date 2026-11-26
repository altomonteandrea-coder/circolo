<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<html>
<head>
<title>Le mie prenotazioni</title>
</head>
<body>
	<%@ include file="menuCircolo.jsp"%>
	<h1>Le mie prenotazioni</h1>
	<table border="1" cellpadding="6">
		<tr>
			<th>Data</th>
			<th>Ora</th>
			<th>Durata</th>
			<th>Campo</th>
			<th>Prezzo</th>
			<th>Avviso</th>
			<th>Risultato</th>
			<th>Azioni</th>
		</tr>
		<s:iterator value="prenotazioni">
			<tr>
				<td><s:property value="dataItaliana" /></td>
				<td><s:property value="oraInizio" /></td>
				<td><s:property value="durata" /> min</td>
				<td><s:property value="campo.nome" /></td>
				<td><s:property value="prezzo" /> €</td>
				<td><s:if test="inConflitto()">
						<b>Attenzione: campo chiuso (<s:property
								value="campo.motivoChiusura" />). Modifica o disdici.
						</b>
					</s:if></td>
				<td><s:if test="risultato != null">
						<s:property value="risultato.punteggio" />
					</s:if></td>
				<td><s:if test="giaIniziata()">
						<%-- partita passata: si può solo inserire il risultato --%>
						<a href="risultatoForm.action?id=<s:property value='id'/>">Risultato</a>
					</s:if> <s:else>
						<a href="prenotaForm.action?id=<s:property value="id" />">Modifica</a>
						| <a href="disdici.action?id=<s:property value="id" />"
							onclick="return confirm('Vuoi davvero disdire questa prenotazione?')">Disdici</a>
						<s:if test="serie != null">
							| <a href="disdiciSerie.action?id=<s:property value='serie.id'/>"
								onclick="return confirm('Vuoi davvero disdire TUTTE le prenotazioni della serie?')">Disdici
								tutta la serie</a>
						</s:if>
					</s:else></td>
			</tr>
		</s:iterator>
	</table>

	<h2>Partite a cui partecipi</h2>
	<s:if test="partecipazioni.isEmpty()">
		<p>Non partecipi a nessuna partita aperta.</p>
	</s:if>
	<s:else>
		<table border="1" cellpadding="6">
			<tr>
				<th>Data</th>
				<th>Ora</th>
				<th>Durata</th>
				<th>Campo</th>
				<th>Organizzatore</th>
				<th>Giocatori</th>
				<th>Risultato</th>
			</tr>
			<s:iterator value="partecipazioni">
				<tr>
					<td><s:property value="dataItaliana" /></td>
					<td><s:property value="oraInizio" /></td>
					<td><s:property value="durata" /> min</td>
					<td><s:property value="campo.nome" /></td>
					<td><s:property value="intestatario()" /></td>
					<td><s:iterator value="partecipanti">
							<s:property value="nome" />
						</s:iterator> <s:if test="ospitiPartita != null">
							<s:property value="ospitiPartita" /> (ospiti)
						</s:if></td>
					<td><s:if test="risultato != null">
							<s:property value="risultato.punteggio" />
						</s:if></td>
				</tr>
			</s:iterator>
		</table>
	</s:else>
</body>
</html>