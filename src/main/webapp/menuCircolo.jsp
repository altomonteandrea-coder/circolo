<%@ page pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/stile.css?v=4">
<div class="barra">
	<nav class="menu">
		<s:if test="#session.giocatore != null">
			<a href="home.action">Home</a>
			<a href="disponibilita.action">Prenota un campo</a>
			<a href="partiteAperte.action">Partite aperte</a>
			<a href="miePrenotazioni.action">Le mie prenotazioni</a>
			<a href="campi.action">Campi e prezzi</a>
			<a href="logout.action" class="destra">Esci</a>
		</s:if>
		<s:elseif test="#session.admin != null">
			<a href="adminPrenotazioni.action">Tutte le prenotazioni</a>
			<a href="prenotaForm.action">Prenota per un cliente</a>
			<a href="disponibilita.action">Disponibilità</a>
			<a href="partiteAperte.action">Partite aperte</a>
			<a href="adminCampi.action">Gestione campi</a>
			<a href="adminStatistiche.action">Statistiche</a>
			<a href="logout.action" class="destra">Esci</a>
		</s:elseif>
		<s:else>
			<a href="campi.action">Campi e prezzi</a>
			<a href="disponibilita.action">Disponibilità</a>
			<a href="partiteAperte.action">Partite aperte</a>
			<a href="loginForm.action" class="destra">Accedi</a>
			<a href="registrazioneForm.action">Registrati</a>
		</s:else>
	</nav>
</div>
<script>
	// evidenzio la voce del menù della pagina in cui mi trovo
	var pagina = location.pathname.split('/').pop();
	document.querySelectorAll('nav.menu a').forEach(function(link) {
		if (link.getAttribute('href') == pagina)
			link.classList.add('attiva');
	});

	
</script>