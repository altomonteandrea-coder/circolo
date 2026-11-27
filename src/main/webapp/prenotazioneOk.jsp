<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<html>
<head>
<title>Prenotazione confermata</title>
</head>
<body>
	<%@ include file="menuCircolo.jsp"%>
	<h1>Prenotazione confermata</h1>

	<s:if test="settimane > 1">
		<p>
			Prenotazione ripetuta ogni settimana per
			<s:property value="settimane" />
			settimane, a partire da:
		</p>
	</s:if>

	<div class="avviso">
		<p>
			<b><s:property value="prenotazione.campo.nome" /></b>,
			<s:property value="prenotazione.dataItaliana" />
			alle
			<s:property value="prenotazione.oraInizio" />
			(
			<s:property value="prenotazione.durata" />
			minuti):
			<s:property value="prenotazione.prezzo" />
			€
		</p>
		<s:if test="prenotazione.postiLiberi > 0">
			<p>
				La partita compare tra le <a href="partiteAperte.action">partite
					aperte</a>: mancano
				<s:property value="prenotazione.postiLiberi" />
				giocatori.
			</p>
		</s:if>
	</div>

	<s:if test="ciSonoDateSaltate">
		<p>
			Attenzione: queste date non sono state prenotate (campo occupato o
			chiuso):
			<s:iterator value="saltate" status="st">
				<s:property />
				<s:if test="!#st.last">, </s:if>
			</s:iterator>
		</p>
	</s:if>

	<s:if test="#session.giocatore != null">
		<p class="nota">
			Puoi modificare o disdire la prenotazione fino a
			<s:property value="orePreavviso" />
			ora prima dell'inizio. Dopo, per qualsiasi cambio, contatta il
			circolo.
		</p>
	</s:if>

	<p>
		<a class="bottone" href="miePrenotazioni.action">Vai alle mie
			prenotazioni</a>
	</p>
</body>
</html>