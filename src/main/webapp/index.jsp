<%
String usuario = (String) session.getAttribute("usuario");
String rol = (String) session.getAttribute("rol");
%>

<!DOCTYPE html>

<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>FDP Fátima</title>
    <link rel="stylesheet" href="estilos/style.css">
</head>

<body>

<header class="header">

    <div class="menu container">

        <a href="index.jsp" class="logo">FDP</a>

        <input type="checkbox" id="menu">

        <label for="menu">
            <img src="img/menu.png" class="menu-icono" alt="Menú">
        </label>
   <nav class="navbar">
    <ul>

        <li><a href="index.jsp">Inicio</a></li>
        <li><a href="#">Servicios</a></li>
        <li><a href="productos">Productos</a></li>

        <% if(usuario == null){ %>

            <li><a href="login.jsp">Iniciar Sesión</a></li>

   <% } else { %>

<% if("ADMIN".equals(rol)){ %>

    <li><a href="admin.jsp">Panel Admin</a></li>

<% } else { %>

    <li><a href="carrito.jsp">Carrito</a></li>

    <li><a href="misPedidos">Mis Pedidos</a></li>

<% } %>

<li><a href="logout">Cerrar Sesión</a></li>


<% } %>


    </ul>
</nav>

    </div>

    <div class="header-content container">

        <div class="header-txt">

            <span>Especial</span>

            <h1>Hamburguesa</h1>

            <p>
                Lorem ipsum, dolor sit amet consectetur adipisicing elit.
                Dignissimos totam corrupti labore ullam ratione fugit quas atque commodi!
                Deleniti, eligendi. Et eligendi eius sapiente commodi corporis doloribus
                ducimus quidem esse?
            </p>

            <a href="#" class="btn-1">Más Información</a>

        </div>

        <div class="header-ing">
            <img src="img/bg.png" alt="Hamburguesa">
        </div>

    </div>

</header>

<section class="services container">

    <div class="services-1">
        <img src="img/s1.svg" alt="">
        <h3>Servicio 1</h3>
        <p>
            Lorem ipsum, dolor sit amet consectetur adipisicing elit.
            Maiores nemo provident sint vitae cumque? Deserunt officia
        </p>
    </div>

    <div class="services-1">
        <img src="img/s2.svg" alt="">
        <h3>Servicio 2</h3>
        <p>
            Lorem ipsum, dolor sit amet consectetur adipisicing elit.
            Maiores nemo provident sint vitae cumque? Deserunt officia
        </p>
    </div>

    <div class="services-1">
        <img src="img/s3.svg" alt="">
        <h3>Servicio 3</h3>
        <p>
            Lorem ipsum, dolor sit amet consectetur adipisicing elit.
            Maiores nemo provident sint vitae cumque? Deserunt officia
        </p>
    </div>

</section>

<section class="info container">

    <div class="info-1">
        <img src="img/h1.png" alt="">
    </div>

    <div class="info-2">

        <h2>Descuentos a diario</h2>

        <p>
            Lorem ipsum dolor, sit amet consectetur adipisicing elit.
            Debitis voluptates? Ullam, molestias.
        </p>

        <a href="#" class="btn-1">Información</a>

    </div>

</section>

<footer class="footer container">

    <div class="link">
        <h3>FDP</h3>
        <ul>
            <li><a href="#">Inicio</a></li>
            <li><a href="#">Productos</a></li>
            <li><a href="#">Promociones</a></li>
            <li><a href="#">Contacto</a></li>
        </ul>
    </div>

    <div class="link">
        <h3>Servicios</h3>
        <ul>
            <li><a href="#">Delivery</a></li>
            <li><a href="#">Reservas</a></li>
            <li><a href="#">Eventos</a></li>
            <li><a href="#">Sucursales</a></li>
        </ul>
    </div>

    <div class="link">
        <h3>Ayuda</h3>
        <ul>
            <li><a href="#">Preguntas</a></li>
            <li><a href="#">Soporte</a></li>
            <li><a href="#">Términos</a></li>
            <li><a href="#">Privacidad</a></li>
        </ul>
    </div>

    <div class="link">
        <h3>Redes</h3>
        <ul>
            <li><a href="#">Instagram</a></li>
            <li><a href="#">Facebook</a></li>
            <li><a href="#">TikTok</a></li>
            <li><a href="#">WhatsApp</a></li>
        </ul>
    </div>

</footer>

</body>
</html>