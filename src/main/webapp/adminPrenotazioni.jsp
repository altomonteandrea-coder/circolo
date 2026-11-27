<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<html>
<head>
<title>Tutte le prenotazioni</title>
</head>
<body>
	<%@ include file="menuCircolo.jsp"%>
	<h1>Tutte le prenotazioni</h1>

	<form action="adminPrenotazioni.action" class="ricerca">
		<input type="search" name="cerca" list="nomiGiocatori"
			autocomplete="off" onfocus="this.select()"
			value="<s:property value='cerca'/>"
			placeholder="Nome del giocatore o dell'ospite">
		<datalist id="nomiGiocatori">
			<s:iterator value="giocatori">
				<option
					value="<s:property value='nome'/> <s:property value='cognome'/>">
			</s:iterator>
		</datalist>
		<s:select name="idCampo" list="campi" listKey="id" listValue="nome"
			headerKey="0" headerValue="Tutti i campi" theme="simple" />
		<label><s:checkbox name="soloFuture" theme="simple" /> Solo
			future</label> <input type="submit" value="Cerca">
		<s:if test="filtriAttivi">
			<a href="adminPrenotazioni.action">Mostra tutte</a>
		</s:if>
	</form>

	<s:if test="nessunRisultato">
		<p>Nessuna prenotazione trovata.</p>
	</s:if>
	<s:else>
		<table border="1" cellpadding="6">
			<tr>
				<th>Data</th>
				<th>Ora</th>
				<th>Durata</th>
				<th>Campo</th>
				<th>Intestata a</th>
				<th>Giocatori</th>
				<th>Prezzo</th>
				<th>Avviso</th>
				<th>Azioni</th>
			</tr>
			<s:iterator value="prenotazioni">
				<tr>
					<td><s:property value="dataItaliana" /></td>
					<td><s:property value="oraInizio" /></td>
					<td><s:property value="durata" /> min</td>
					<td><s:property value="campo.nome" /></td>
					<td><s:property value="intestatario()" /></td>
					<td><s:if test="senzaGiocatori()">
							<span class="vuoto">—</span>
						</s:if> <s:else>
							<s:iterator value="partecipanti">
								<s:property value="nome" />
							</s:iterator>
							<s:if test="ospitiPartita != null">
								<s:property value="ospitiPartita" /> (ospiti)
							</s:if>
							<s:if test="postiLiberi > 0">
								<b>partita aperta: mancano <s:property value="postiLiberi" /></b>
							</s:if>
						</s:else></td>
					<td><s:property value="prezzo" /> €</td>
					<td><s:if test="inConflitto()">
							<b>Campo chiuso: avvisare al <s:property
									value="telefonoContatto()" /></b>
						</s:if> <s:else>
							<span class="vuoto">—</span>
						</s:else></td>
					<td class="azioni"><s:if test="giaIniziata()">
							<a href="risultatoForm.action?id=<s:property value='id'/>">Risultato</a>
						</s:if> <s:else>
							<a href="prenotaForm.action?id=<s:property value="id" />">Modifica</a>
							| <a class="elimina"
								href="adminElimina.action?id=<s:property value="id" />"
								onclick="return confirm('Vuoi davvero eliminare questa prenotazione?')">Elimina</a>
							<s:if test="serie != null">
								| <a class="elimina"
									href="disdiciSerie.action?id=<s:property value='serie.id'/>"
									onclick="return confirm('Vuoi davvero eliminare TUTTE le prenotazioni della serie?')">Elimina
									serie</a>
							</s:if>
						</s:else></td>
				</tr>
			</s:iterator>
		</table>
	</s:else>
</body>
</html>