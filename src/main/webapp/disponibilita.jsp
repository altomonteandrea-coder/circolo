<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<html>
<head>
<title>Disponibilità</title>
</head>
<body>
	<%@ include file="menuCircolo.jsp"%>
	<h1>
		Disponibilità del
		<s:property value="dataItaliana" />
	</h1>

	<s:form action="disponibilita">
		<s:textfield name="data" label="Giorno" type="date"
			onchange="this.form.submit()" />
	</s:form>

	<table border="1" cellpadding="6">
		<tr>
			<th>Ora</th>
			<s:iterator value="campi">
				<th><s:property value="nome" /></th>
			</s:iterator>
		</tr>
		<s:iterator value="fasce">
			<tr>
				<td><s:property value="ora" /></td>
				<s:iterator value="stati" status="st">
					<td><s:if test="top == 'libero'">
							<a
								href="prenotaForm.action?idCampo=<s:property value="campi[#st.index].id" />&data=<s:property value="data" />&ora=<s:property value="ora" />">libero</a>
						</s:if> <s:else>
							<s:property />
						</s:else></td>
				</s:iterator>
			</tr>
		</s:iterator>
	</table>
</body>
</html>