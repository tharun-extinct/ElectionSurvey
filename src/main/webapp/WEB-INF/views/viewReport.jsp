<%@page isELIgnored="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<html>
<body bgcolor="lavender">
<h1><center>Election Survey Report</center></h1>


			<center>
			<table border="1" cellpadding="8" cellspacing="0">
			  <tr>
			    <th>Name</th>
			    <th>Email Id</th>
			    <th>Rating For BKJ</th>
			    <th>Rating For CFG</th>
			    <th>Rating For Others</th>
			  </tr>
			  <c:forEach var="survey" items="${surveyList}">
			  <tr>
			    <td>${survey.name}</td>
			    <td>${survey.emailId}</td>
			    <td>${survey.ratingForBKJ}</td>
			    <td>${survey.ratingForCFG}</td>
			    <td>${survey.ratingForOthers}</td>
			  </tr>
			  </c:forEach>
			</table>
			</center>
	
			
	<center>	<a href="index">Back to Home</a></center>
	
	<br>
	<br>
	
</body>
</html>