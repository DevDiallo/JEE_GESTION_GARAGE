<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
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
<form action="Controller" method="POST">
<label for="immat">Immatriculation</label>
<input id="immat" name="immat_suppri" type="text"/>
<button name="btn-suppri" type="submit" value="Supprimer">Supprimer</button>
</form>
</body>
</html>