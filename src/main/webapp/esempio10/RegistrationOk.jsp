<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<html>
	<head>
    <title><s:text name="title.registrationok" /></title>
	</head>

	<body>

	  <hr>
	    <h3><s:text name="title.registrationok" /></h3>  
	    <div style="background-color:#aaffcc;"><s:actionmessage/></div>
	    
	    <div>    
        <p>
        <s:text name="text.registrationok">
          <s:param value="user.name" />
          <s:param value="user.username" />
          <s:param value="user.password" />
        </s:text>
        <p>La tua data di nascita è <s:date name="user.dataDiNascita"/>
 

        <br />
        Grazie.
        </div>
      <hr>
	</body>
	
</html>
