<%@ page pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/stile.css?v=4">
<div class="barra">
	<nav class="menu">
		<s:if test="#session.giocatore != null">
			<a href="home.action"><s:text name="menu.home" /></a>
			<a href="disponibilita.action"><s:text name="menu.prenota" /></a>
			<a href="partiteAperte.action"><s:text name="menu.partiteAperte" /></a>
			<a href="miePrenotazioni.action"><s:text
					name="menu.miePrenotazioni" /></a>
			<a href="campi.action"><s:text name="menu.campi" /></a>
			<a href="logout.action" class="destra"><s:text name="menu.esci" /></a>
		</s:if>
		<s:elseif test="#session.admin != null">
			<a href="adminPrenotazioni.action"><s:text name="menu.tutte" /></a>
			<a href="prenotaForm.action"><s:text name="menu.prenotaCliente" /></a>
			<a href="disponibilita.action"><s:text name="menu.disponibilita" /></a>
			<a href="partiteAperte.action"><s:text name="menu.partiteAperte" /></a>
			<a href="adminCampi.action"><s:text name="menu.gestioneCampi" /></a>
			<a href="adminStatistiche.action"><s:text name="menu.statistiche" /></a>
			<a href="logout.action" class="destra"><s:text name="menu.esci" /></a>
		</s:elseif>
		<s:else>
			<a href="campi.action"><s:text name="menu.campi" /></a>
			<a href="disponibilita.action"><s:text name="menu.disponibilita" /></a>
			<a href="partiteAperte.action"><s:text name="menu.partiteAperte" /></a>
			<a href="loginForm.action" class="destra"><s:text
					name="menu.accedi" /></a>
			<a href="registrazioneForm.action"><s:text name="menu.registrati" /></a>
		</s:else>
		<%-- cambio lingua: l'interceptor i18n legge request_locale e se lo ricorda in sessione --%>
		<a href="?request_locale=it" class="lingua">IT</a> <a
			href="?request_locale=en" class="lingua">EN</a>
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