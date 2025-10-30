<%-- 
    Document   : panelAdminGFAA
    Created on : 29 oct 2025, 19:40:30
    Author     : HP
--%>
<%@page import="Modelo.UsuarioGFAA"%> <%-- <--- CORRECCIÓN 1: La importación DEBE ir en una directiva page --%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    // Obtener la sesión actual sin crear una nueva si no existe
    // CORRECCIÓN 2: La variable 'session' YA existe como objeto implícito de JSP. 
    // Si la re-declaras (HttpSession session = request.getSession(false);) causa el error de duplicidad. 
    // Usamos el objeto implícito 'session' directamente.
    
    // El objeto implícito 'session' ya contiene request.getSession(), pero para la seguridad se recomienda usar request.getSession(false)
    HttpSession sesionActual = request.getSession(false); 
    
    // Usamos un nombre diferente (sesionActual) si quieres obtenerla de forma segura
    
    // Verificar si el usuario está logeado y si su rol es "Administrador"
    if (sesionActual == null || sesionActual.getAttribute("usuarioLogeadoGFAA") == null || 
        !"Administrador".equals(sesionActual.getAttribute("rolGFAA"))) {
        
        // Si no es Administrador o no está logeado, redirigir al login
        response.sendRedirect(request.getContextPath() + "/index.jsp");
        return; 
    }
    
    // CORRECCIÓN 3: Al tener el import correcto, UsuarioGFAA es reconocido.
    // Usamos el nuevo nombre de la sesión: sesionActual
    UsuarioGFAA usuarioLogeado = (UsuarioGFAA)sesionActual.getAttribute("usuarioLogeadoGFAA");
%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Panel de Administración GFAA</title>
    </head>
    <body>
        <h1>Bienvenido Administrador: <%= usuarioLogeado.getNombre_usuario() %></h1>
        <a href="<%= request.getContextPath() %>/CerrarSesionGFAA">Cerrar Sesión</a>
        <h2>📊 Gestión de Reclamos</h2>
        </body>
</html>