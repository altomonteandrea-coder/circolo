<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<html>
<head>
<title>Chiudi campo</title>
</head>
<body>
	<%@ include file="menuCircolo.jsp"%>
	<h1>
		Chiudi
		<s:property value="campo.nome" />
	</h1>
	<s:form action="adminChiudiCampo">
		<s:hidden name="id" />
		<s:textfield name="motivo" label="Motivo" />
		<s:textfield name="dal" label="Chiuso dal (facoltativo)" type="date" />
		<s:textfield name="fino" label="Chiuso fino al (facoltativo)"
			type="date" />
		<s:submit value="Chiudi il campo" />
	</s:form>
</body>
</html>