<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<html>
<head>
<title>Statistiche</title>
</head>
<body>
	<%@ include file="menuCircolo.jsp"%>
	<h1>Statistiche del circolo</h1>

	<div class="riepilogo">
		<div class="numero">
			<span class="valore"><s:property value="totali[0]" /></span> <span
				class="etichetta">prenotazioni in tutto</span>
		</div>
		<div class="numero">
			<span class="valore"><s:text name="formato.prezzo">
					<s:param value="totali[1]" />
				</s:text></span> <span class="etichetta">incasso totale</span>
		</div>
	</div>

	<h2>Per campo</h2>
	<table>
		<tr>
			<th>Campo</th>
			<th>Prenotazioni</th>
			<th>Incasso</th>
		</tr>
		<s:iterator value="perCampo">
			<tr>
				<td><s:property value="top[0]" /></td>
				<td><s:property value="top[1]" /></td>
				<td><s:text name="formato.prezzo">
						<s:param value="top[2]" />
					</s:text></td>
			</tr>
		</s:iterator>
	</table>

	<h2>Le ore più richieste</h2>
	<table>
		<tr>
			<th>Ora di inizio</th>
			<th>Prenotazioni</th>
		</tr>
		<s:iterator value="ore">
			<tr>
				<td><s:property value="top[0]" /></td>
				<td><s:property value="top[1]" /></td>
			</tr>
		</s:iterator>
	</table>

	<h2>I giocatori più attivi</h2>
	<table>
		<tr>
			<th>Giocatore</th>
			<th>Prenotazioni</th>
		</tr>
		<s:iterator value="giocatori">
			<tr>
				<td><s:property value="top[0]" /> <s:property value="top[1]" /></td>
				<td><s:property value="top[2]" /></td>
			</tr>
		</s:iterator>
	</table>
</body>
</html>