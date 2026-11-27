<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<html>
<head>
<title>Prenota</title>
</head>
<body>
	<%@ include file="menuCircolo.jsp"%>
	<h1>Prenota un campo</h1>
	<s:actionerror />
	<s:if test="#session.giocatore != null">
		<p class="nota">
			Potrai modificare o disdire la prenotazione fino a
			<s:property value="orePreavviso" />
			ora prima dell'inizio. Dopo, per qualsiasi cambio, contatta il
			circolo.
		</p>
	</s:if>
	<s:form action="prenota">
		<s:hidden name="id" />
		<s:if test="#session.admin != null">
			<s:select id="sceltaGiocatore" name="idGiocatore"
				label="Per il giocatore" list="giocatori" listKey="id"
				listValue="nome + ' ' + cognome" headerKey="0"
				headerValue="Ospite (non registrato)" onchange="aggiornaOspite()" />
			<s:textfield id="nomeOspite" name="nomeOspite" label="Nome ospite" />
			<s:textfield id="telefonoOspite" name="telefonoOspite"
				label="Telefono ospite" />
		</s:if>
		<s:select name="idCampo" label="Campo" list="campi" listKey="id"
			listValue="nome" />
		<s:textfield name="data" label="Data" type="date" />
		<s:select name="ora" label="Ora di inizio" list="orari" />
		<s:select name="durata" label="Durata"
			list="#{'60':'60 minuti', '90':'90 minuti'}" />
		<s:select name="postiLiberi" label="Cerchi altri giocatori?"
			list="#{'0':'No, siamo al completo', '1':'Sì, ne manca 1 (partita aperta)', '2':'Sì, ne mancano 2 (partita aperta)', '3':'Sì, ne mancano 3 (partita aperta)'}" />
		<s:if test="id == 0">
			<s:select name="settimane" label="Ripeti ogni settimana"
				list="#{'1':'Solo questa volta', '2':'2 settimane', '3':'3 settimane', '4':'4 settimane', '5':'5 settimane', '6':'6 settimane', '7':'7 settimane', '8':'8 settimane', '9':'9 settimane', '10':'10 settimane', '11':'11 settimane', '12':'12 settimane'}" />
		</s:if>
		<s:submit value="Prenota" />
	</s:form>

	<s:if test="#session.admin != null">
		<script>
			// i campi dell'ospite si possono scrivere solo se è scelto "Ospite" (valore 0)
			function aggiornaOspite() {
				var ospite = document.getElementById('sceltaGiocatore').value == '0';
				document.getElementById('nomeOspite').disabled = !ospite;
				document.getElementById('telefonoOspite').disabled = !ospite;
			}
			aggiornaOspite(); // anche all'apertura della pagina
		</script>
	</s:if>
</body>
</html>