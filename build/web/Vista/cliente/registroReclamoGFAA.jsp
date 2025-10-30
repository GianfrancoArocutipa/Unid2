<%-- 
    Document   : registroReclamoGFAA
    Created on : 29 oct 2025, 19:41:07
    Author     : HP
--%>
<%@page import="Modelo.UsuarioGFAA"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%> <%-- Importamos JSTL (Requisito 8) --%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    // (Filtro de Seguridad que definimos antes)
    // Asegúrate de usar la directiva import="modelo.UsuarioGFAA" y la variable sesionActual
    HttpSession sesionActual = request.getSession(false); 
    if (sesionActual == null || sesionActual.getAttribute("usuarioLogeadoGFAA") == null || 
        !"Cliente".equals(sesionActual.getAttribute("rolGFAA"))) {
        response.sendRedirect(request.getContextPath() + "/index.jsp");
        return;
    }
    UsuarioGFAA usuarioLogeado = (UsuarioGFAA)sesionActual.getAttribute("usuarioLogeadoGFAA");
%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Registro de Reclamo GFAA - Cliente</title>
    </head>
    <body>
        <h1>Bienvenido Cliente: <%= usuarioLogeado.getNombre_usuario() %></h1>
        <p><a href="<%= request.getContextPath() %>/CerrarSesionGFAA">Cerrar Sesión</a> | <a href="<%= request.getContextPath() %>/ControladorReclamoGFAA?accion=listar">Ver Mis Reclamos</a></p>
        <hr>
        <h2>📋 Formulario de Registro de Reclamos</h2>
        
        <%-- Muestra la Confirmación Visual (Requisito 3) --%>
        <c:if test="${not empty mensajeExitoGFAA}">
            <p style="color: green; font-weight: bold;">✅ ${mensajeExitoGFAA}</p>
        </c:if>
        <c:if test="${not empty mensajeErrorGFAA}">
            <p style="color: red; font-weight: bold;">❌ ${mensajeErrorGFAA}</p>
        </c:if>
        
        <form action="<%= request.getContextPath() %>/ControladorReclamoGFAA" method="POST">
            
            <label for="txtCategoria">Categoría:</label><br>
            <select name="txtCategoria" required>
                <option value="">-- Seleccione una Categoría --</option>
                <%-- Iteración sobre la lista de categorías (Requisito 8: Vista JSP clara) --%>
                <c:forEach var="cat" items="${categoriasGFAA}">
                    <option value="${cat.id_categoria}">${cat.nombre_categoria}</option>
                </c:forEach>
            </select><br><br>
            
            <label for="txtDescripcion">Descripción del Reclamo:</label><br>
            <textarea name="txtDescripcion" rows="5" cols="40" required></textarea><br><br>
            
            <p>Estado Inicial: **Pendiente**</p>
            
            <input type="submit" name="accion" value="RegistrarReclamo">
        </form>
    </body>
</html>