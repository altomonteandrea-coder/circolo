<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<html>
<head>
<title>Registrazione Effettuata</title>
</head>

<body>

	<hr>
	<h3>Registrazione Effettuata</h3> 
	    <div style="background-color:#aaffcc;"><s:actionmessage/></div>
	       
        <p>

		Caro <s:property value="user.name" />, 
		sei stato registrato nel sistema con 
		username <i> <s:property value="user.username" /></i> e 
		password <i><s:property value="user.password" /></i>  <br /> 
		Grazie.
	</p>
	<hr>
</body>
	
</html>
