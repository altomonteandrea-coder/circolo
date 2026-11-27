<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<html>
<head>
<title>Disponibilità</title>
</head>
<body>
	<%@ include file="menuCircolo.jsp"%>
	<h1>Disponibilità</h1>

	<div class="barra-settimana">
		<form action="disponibilita.action" class="scelta-campo">
			<label for="campo">Campo</label>
			<s:select id="campo" name="idCampo" list="campi" listKey="id"
				listValue="nome" theme="simple" onchange="this.form.submit()" />
			<input type="hidden" name="data" value="<s:property value='data'/>">
		</form>

		<div class="navigazione">
			<a class="freccia" title="Settimana precedente"
				href="disponibilita.action?idCampo=<s:property value='idCampo'/>&data=<s:property value='settimanaPrima'/>">&#9664;</a>
			<span class="periodo"><s:property value="periodo" /></span> <a
				class="freccia" title="Settimana successiva"
				href="disponibilita.action?idCampo=<s:property value='idCampo'/>&data=<s:property value='settimanaDopo'/>">&#9654;</a>
		</div>

		<a class="oggi"
			href="disponibilita.action?idCampo=<s:property value='idCampo'/>">Oggi</a>
	</div>

	<table class="calendario">
		<tr>
			<th>Ora</th>
			<s:iterator value="intestazioni">
				<th><s:property /></th>
			</s:iterator>
		</tr>
		<s:iterator value="fasce">
			<tr>
				<td class="ora"><s:property value="ora" /></td>
				<s:iterator value="stati" status="st">
					<s:if test="top == 'libero'">
						<td class="libero"><a
							href="prenotaForm.action?idCampo=<s:property value='idCampo'/>&data=<s:property value='giorniIso[#st.index]'/>&ora=<s:property value='ora'/>">libero</a></td>
					</s:if>
					<s:elseif test="top == 'occupato'">
						<td class="occupato">occupato</td>
					</s:elseif>
					<s:elseif test="top == 'chiuso'">
						<td class="chiuso">chiuso</td>
					</s:elseif>
					<s:else>
						<td class="passato"></td>
					</s:else>
				</s:iterator>
			</tr>
		</s:iterator>
	</table>
</body>
</html>