<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Registro</title>
    <link rel="stylesheet" href="estilos/style.css">
</head>
<body>

<div class="login-container">

    <h2>Crear Cuenta</h2>

    <form action="registro" method="post">

        <input
            type="text"
            name="usuario"
            placeholder="Usuario"
            required>

        <input
            type="email"
            name="email"
            placeholder="Correo"
            required>

        <input
            type="password"
            name="password"
            placeholder="Contraseña"
            required>

        <button type="submit">
            Registrarse
        </button>

    </form>

    <p>
        ¿Ya tienes una cuenta?
        <a href="login.jsp">
            Inicia sesión aquí
        </a>
    </p>

</div>

</body>
</html>