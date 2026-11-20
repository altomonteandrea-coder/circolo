<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<html>
<head>
<title>Registrazione Effettuata</title>
</head>

<body>

	<hr>
	<h3>Registrazione Effettuata</h3>
	<p>
		Caro <s:property value="user.name" />, 
		sei stato registrato nel sistema con 
		username <i> <s:property value="user.username" /></i>, 
		password <i><s:property value="user.password" /></i> e 
		email <i><s:property value="user.email" /></i> <br /> 
		Grazie.
	</p>
	<hr>
</body>

</html>

