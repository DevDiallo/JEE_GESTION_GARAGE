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
<form action="Controller" method="post">
	<label for="immat_modif">Immatriculation </label>
	<input id="immat" name="immat_modif" type="text"/><br>
	<label for="mar_modif">Marque </label>
	<input id="mar" name="mar_modif" type="text"/><br>
	<label for="mod_modif">Modele </label>
	<input id="mod" name="mod_modif" type="text"/><br>
	<label for="et_modif">Etat 
		<select id="et" name="et_modif">
			<option value="pris en charge">pris en charge</option>
			<option value="en cours">en cours</option>
			<option value="termine">termine</option>
		</select>
	</label><br>
	<button name="btn-modif" type="submit" value="Modifier">Modifier</button>
</form>
</body>
</html>