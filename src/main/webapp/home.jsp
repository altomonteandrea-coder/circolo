<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<html>
<head>
<title>Home</title>
</head>
<body>
	<%@ include file="menuCircolo.jsp"%>

	<h1>
		Bentornato
		<s:property value="giocatore.nome" />
		!
	</h1>

	<s:if test="prossima != null">
		<p class="nota">
			Puoi modificare o disdire le tue prenotazioni fino a
			<s:property value="orePreavviso" />
			ora prima dell'inizio.
		</p>
		<div class="avviso promemoria">
			<span class="icona">📅</span>
			<div>
				<p>
					La tua prossima partita è il <b><s:property
							value="prossima.dataItaliana" /></b> alle <b><s:property
							value="prossima.oraInizio" /></b> sul campo
					<s:property value="prossima.campo.nome" />
					(
					<s:property value="prossima.durata" />
					minuti).
				</p>
				<s:if test="puoRipetere">
					<p>Vuoi giocare anche nelle prossime settimane, stesso giorno e
						stessa ora?</p>
					<a class="bottone"
						href="prenotaForm.action?idCampo=<s:property value='prossima.campo.id'/>&data=<s:property value='settimanaDopo'/>&ora=<s:property value='prossima.oraInizio'/>">Prenota
						dalla settimana dopo</a>
				</s:if>
			</div>
		</div>
	</s:if>
	<s:else>
		<p>Non hai partite in programma: è il momento giusto per
			prenotare!</p>
	</s:else>

	<h2>Cosa vuoi fare?</h2>
	<div class="azioni">
		<a class="card principale" href="disponibilita.action"> <span
			class="icona">🎾</span> <span class="titolo">Prenota un campo</span>
			<span class="descrizione">Controlla gli orari liberi e blocca
				un campo</span>
		</a> <a class="card" href="partiteAperte.action"> <span class="icona">👥</span>
			<span class="titolo">Partite aperte</span> <span class="descrizione">Unisciti
				a una partita a cui manca qualcuno</span>
		</a> <a class="card" href="miePrenotazioni.action"> <span
			class="icona">📋</span> <span class="titolo">Le mie
				prenotazioni</span> <span class="descrizione">Modifica, disdici o
				inserisci un risultato</span>
		</a>
	</div>
</body>
</html>