<%-- 
    Document   : index
    Created on : 29 oct 2025, 18:30:33
    Author     : HP
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Login - Sistema de Reclamos GFAA</title>
    </head>
    <body>
        <h1>Login</h1>
        <%-- Muestra el mensaje de error si existe --%>
        <% if (request.getAttribute("mensajeGFAA") != null) { %>
            <p style="color:red;"><%= request.getAttribute("mensajeGFAA") %></p>
        <% } %>

        <form action="LoginGFAA" method="POST">
            Email: <input type="text" name="txtEmail" required><br>
            Password: <input type="password" name="txtPassword" required><br>
            
            <%-- INTEGRACIÓN DEL CAPTCHA (Ahora llama al Servlet) --%>
            <label for="txtCaptcha">Ingrese Captcha:</label> 
            <img src="CaptchaGFAA" alt="CAPTCHA" style="vertical-align: middle; border: 1px solid #ccc;"><br>
            <input type="text" name="txtCaptcha" required><br>
            
            <input type="submit" name="accion" value="Ingresar">
        </form>
    </body>
</html>