<%@ page pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<p>
	<a href="campi.action">Campi e prezzi</a> | <a
		href="disponibilita.action">Disponibilità</a> | <a
		href="partiteAperte.action">Partite aperte padel</a> |
	<s:if test="#session.giocatore != null">
		<a href="prenotaForm.action">Prenota</a> |
		<a href="miePrenotazioni.action">Le mie prenotazioni</a> |
		<a href="logout.action">Esci</a>
	</s:if>
	<s:elseif test="#session.admin != null">
		<a href="prenotaForm.action">Prenota</a> |
		<a href="adminPrenotazioni.action">Tutte le prenotazioni</a> |
		<a href="adminCampi.action">Gestione campi</a> |
		<a href="logout.action">Esci</a>
	</s:elseif>
	<s:else>
		<a href="loginForm.action">Accedi</a> |
		<a href="registrazioneForm.action">Registrati</a>
	</s:else>
</p>
<hr>