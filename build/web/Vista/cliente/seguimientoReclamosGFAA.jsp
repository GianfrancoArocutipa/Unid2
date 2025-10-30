<%-- 
    Document   : seguimientoReclamosGFAA
    Created on : 29 oct 2025, 19:57:56
    Author     : HP
--%>

<%@page import="modelo.UsuarioGFAA"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    // Filtro de Seguridad
    HttpSession sesionActual = request.getSession(false); 
    if (sesionActual == null || sesionActual.getAttribute("usuarioLogeadoGFAA") == null || 
        !"Cliente".equals(sesionActual.getAttribute("rolGFAA"))) {
        response.sendRedirect(request.getContextPath() + "/index.jsp");
        return;
    }
    UsuarioGFAA usuarioLogeado = (UsuarioGFAA)sesionActual.getAttribute("usuarioLogeadoGFAA");
    
    // Si la lista de reclamos no existe, se llama al controlador para que la cargue (caso de acceso directo)
    if (request.getAttribute("listaReclamosGFAA") == null) {
        request.getRequestDispatcher("/ControladorReclamoGFAA?accion=listar").forward(request, response);
        return;
    }
%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Seguimiento de Reclamos GFAA</title>
        <style>
            table { width: 90%; border-collapse: collapse; margin-top: 20px; }
            th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }
            th { background-color: #f2f2f2; }
            .pendiente { color: #FFA500; font-weight: bold; }
            .en-atencion { color: #008CBA; font-weight: bold; }
            .resuelto { color: #4CAF50; font-weight: bold; }
        </style>
    </head>
    <body>
        <h1>Seguimiento de Reclamos - <%= usuarioLogeado.getNombre_usuario() %></h1>
        <p><a href="<%= request.getContextPath() %>/CerrarSesionGFAA">Cerrar Sesión</a> | <a href="<%= request.getContextPath() %>/ControladorReclamoGFAA?accion=registro">Registrar Nuevo Reclamo</a></p>
        <hr>
        <h2>📄 Mis Reclamos Registrados</h2>
        
        <c:if test="${empty listaReclamosGFAA}">
            <p>Aún no ha registrado ningún reclamo.</p>
        </c:if>
        
        <%-- Tabla dinámica con JSTL (Requisito 4: Criterio) --%>
        <c:if test="${not empty listaReclamosGFAA}">
            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Descripción (Inicio)</th>
                        <th>Fecha de Registro</th>
                        <th>Estado Actual</th>
                        <th>Acción</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="reclamo" items="${listaReclamosGFAA}">
                        <tr>
                            <td>${reclamo.id_reclamo}</td>
                            <td>${reclamo.descripcion.length() > 50 ? reclamo.descripcion.substring(0, 50).concat('...') : reclamo.descripcion}</td>
                            <td>${reclamo.fecha_registro}</td>
                            <td>
                                <span class="${reclamo.estado == 'Pendiente' ? 'pendiente' : (reclamo.estado == 'En atención' ? 'en-atencion' : 'resuelto')}">
                                    ${reclamo.estado}
                                </span>
                            </td>
                            <td>
                                <a href="<%= request.getContextPath() %>/ControladorReclamoGFAA?accion=verDetalle&idReclamo=${reclamo.id_reclamo}">Ver Detalle/Historial</a>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </c:if>
    </body>
</html>