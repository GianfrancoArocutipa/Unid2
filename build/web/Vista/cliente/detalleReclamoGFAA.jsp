<%-- 
    Document   : detalleReclamoGFAA
    Created on : 29 oct 2025, 19:58:11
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
%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Detalle y Historial de Reclamo GFAA</title>
        <style>
            .historial-table { width: 100%; border-collapse: collapse; margin-top: 15px; }
            .historial-table th, .historial-table td { border: 1px solid #ddd; padding: 10px; text-align: left; }
            .historial-table th { background-color: #f9f9f9; }
        </style>
    </head>
    <body>
        <h1>Detalle del Reclamo ID: ${reclamoDetalleGFAA.id_reclamo}</h1>
        <p><a href="<%= request.getContextPath() %>/CerrarSesionGFAA">Cerrar Sesión</a> | <a href="<%= request.getContextPath() %>/ControladorReclamoGFAA?accion=listar">Volver al Listado</a></p>
        <hr>

        <h2>Información del Reclamo</h2>
        <p><strong>Descripción:</strong> ${reclamoDetalleGFAA.descripcion}</p>
        <p><strong>Estado Actual:</strong> ${reclamoDetalleGFAA.estado}</p>
        <p><strong>Fecha de Registro:</strong> ${reclamoDetalleGFAA.fecha_registro}</p>
        
        <h2>📝 Historial de Atención (Tabla Seguimiento)</h2>
        
        <c:if test="${empty historialSeguimientoGFAA}">
            <p>El reclamo se ha registrado recientemente y aún no tiene historial de atención (bitácora).</p>
        </c:if>

        <c:if test="${not empty historialSeguimientoGFAA}">
            <table class="historial-table">
                <thead>
                    <tr>
                        <th>Fecha y Hora</th>
                        <th>Tipo de Acción</th>
                        <th>Observación/Detalle</th>
                        <th>Atendido por</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="seg" items="${historialSeguimientoGFAA}">
                        <tr>
                            <td>${seg.fecha_accion}</td>
                            <td>${seg.tipo_accion}</td>
                            <td>${seg.observacion}</td>
                            <td>${seg.nombre_usuario_accion} (Admin)</td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </c:if>
    </body>
</html>