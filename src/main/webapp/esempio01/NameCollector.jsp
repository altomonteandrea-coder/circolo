<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<html>

	<head>
    <title>Name Collector</title>
	</head>

	<body>
	    <hr>
		<h4>Inserisci il tuo nome</h4> 	
		<s:form action="HelloWorld">
    	<s:textfield name="name"  label="Nome"/>
    	<s:submit/>
		</s:form>
	    <hr>	
	</body>
	
</html>
