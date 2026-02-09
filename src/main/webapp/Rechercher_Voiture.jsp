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
<label for="immat">Immatriculation</label>
<input id="immat" name="immat_recher" type="text"/>
<button name="btn-recher" type="submit" value="rechercher">Rechercher</button>
</form>
<table border="1">
    <tr>
        <th>Immatriculation</th>
        <th>Marque</th>
        <th>Modèle</th>
        <th>État</th>
    </tr>

    <c:choose>
        <c:when test="${voiture != null}">
            <tr>
                <td>${voiture.immatriculation}</td>
                <td>${voiture.marque}</td>
                <td>${voiture.modele}</td>
                <td>${voiture.etat}</td>
            </tr>
        </c:when>
        <c:otherwise>
            <tr>
                <td>Non trouvée</td>
                <td></td>
                <td></td>
                <td></td>
            </tr>
        </c:otherwise>
    </c:choose>
</table>
</body>
</html>