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
	<input id="immat" name="immat_ajou" type="text"/><br>
	<label for="mar">Marque</label>
	<input id="mar" name="mar_ajou" type="text"/><br>
	<label for="mod">Modele</label>
	<input id="mod" name="mod_ajou" type="text"/><br>
	<label for="et">Etat 
		<select id="et" name="et_ajou">
			<option value="pris en charge">pris en charge</option>
			<option value="en cours">en cours</option>
			<option value="termine">termine</option>
		</select>
	</label><br>
	<button name="btn-ajou" type="submit" value="Ajouter">Ajouter</button>
</form>



</body>
</html>