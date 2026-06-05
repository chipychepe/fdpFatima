<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Iniciar Sesión</title>
    <link rel="stylesheet" href="estilos/style.css">
</head>
<body>

<div class="login-container">

    <h2>Iniciar Sesión</h2>

    <form action="login" method="post">

        <input
            type="text"
            name="usuario"
            placeholder="Usuario"
            required>

        <input
            type="password"
            name="password"
            placeholder="Contraseña"
            required>

        <button type="submit">
            Ingresar
        </button>

    </form>

    <p>
        ¿No tienes una cuenta?
        <a href="registro.jsp">
            Regístrate aquí
        </a>
    </p>

</div>

</body>
</html>