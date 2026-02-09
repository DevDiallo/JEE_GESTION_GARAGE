<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<script type="text/javascript">
	var message = "${message}";
	if (message && message.trim() !== "") {
	    alert(message);
	}
</script>
<form action="Controller" method="GET">
<button name="btn-recup" type="submit" value="recuperer">Recuperer toutes les voitures</button>
</form>
	<table border="1">
        <tr>
            <th>Immatriculation</th>
            <th>Marque</th>
            <th>Modèle</th>
            <th>État</th>
        </tr>
        

        <c:forEach var="v" items="${voitures}">
            <tr>
                <td>${v.immatriculation}</td>
                <td>${v.marque}</td>
                <td>${v.modele}</td>
                <td>${v.etat}</td>
            </tr>
        </c:forEach>
    </table>
</body>
</html>