<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<html>
<head>
<title>Le mie prenotazioni</title>
</head>
<body>
	<%@ include file="menuCircolo.jsp"%>
	<h1>Le mie prenotazioni</h1>

	<s:if test="avviso != null">
		<p class="avviso">
			<s:property value="avviso" />
		</p>
	</s:if>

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
					</s:if> <s:else>
						<span class="vuoto">—</span>
					</s:else></td>
				<td><s:if test="risultato != null">
						<s:property value="risultato.punteggio" />
					</s:if> <s:else>
						<span class="vuoto">—</span>
					</s:else></td>
				<td class="azioni">
					<%-- tre casi: già iniziata, ancora disdicibile, meno di 1 ora all'inizio --%>
					<s:if test="giaIniziata()">
						<a href="risultatoForm.action?id=<s:property value='id'/>">Risultato</a>
					</s:if> <s:elseif test="disdicibile()">
						<a href="prenotaForm.action?id=<s:property value="id" />">Modifica</a>
						| <a class="elimina"
							href="disdici.action?id=<s:property value="id" />"
							onclick="return confirm('<s:if test="numeroIscritti() > 0">Ci sono <s:property value="numeroIscritti()" /> giocatori iscritti a questa partita. </s:if>Vuoi davvero disdire questa prenotazione?')">Disdici</a>
						<s:if test="serie != null">
							| <a class="elimina"
								href="disdiciSerie.action?id=<s:property value='serie.id'/>"
								onclick="return confirm('Vuoi davvero disdire TUTTE le prenotazioni della serie?')">Disdici
								serie</a>
						</s:if>
					</s:elseif> <s:else>
						<span class="vuoto">non più disdicibile (meno di 1 ora)</span>
					</s:else>
				</td>
			</tr>
		</s:iterator>
	</table>

	<h2>Partite a cui partecipi</h2>
	<s:if test="nessunaPartecipazione">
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
				<th>Azioni</th>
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
						</s:if> <s:else>
							<span class="vuoto">—</span>
						</s:else></td>
					<td class="azioni"><s:if test="disdicibile()">
							<a class="elimina"
								href="lasciaPartita.action?id=<s:property value='id'/>"
								onclick="return confirm('Vuoi davvero lasciare questa partita? Il tuo posto tornerà libero.')">Lascia
								la partita</a>
						</s:if> <s:else>
							<span class="vuoto">—</span>
						</s:else></td>
				</tr>
			</s:iterator>
		</table>
	</s:else>
</body>
</html>