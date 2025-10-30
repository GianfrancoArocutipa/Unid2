/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

/**
 *
 * @author HP
 */

import Modelo.ReclamoGFAA;
import Modelo.UsuarioGFAA;
import ModeloDAO.ReclamoDAOGFAA;
import Modelo.SeguimientoGFAA;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet(name = "ControladorReclamoGFAA", urlPatterns = {"/ControladorReclamoGFAA"})
public class ControladorReclamoGFAA extends HttpServlet {
    
    ReclamoDAOGFAA daoReclamoGFAA = new ReclamoDAOGFAA();

    private void procesarSolicitud(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Control de Sesión (aunque se valida en el JSP, es buena práctica)
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("usuarioLogeadoGFAA") == null || 
            !"Cliente".equals(session.getAttribute("rolGFAA"))) {
            response.sendRedirect(request.getContextPath() + "/index.jsp");
            return;
        }
        UsuarioGFAA usuario = (UsuarioGFAA) session.getAttribute("usuarioLogeadoGFAA");

        String accion = request.getParameter("accion");
        
        if ("RegistrarReclamo".equals(accion)) {
            handleRegistroReclamo(request, response, usuario);
            
        } else if ("listar".equals(accion) || accion == null) {
            // Acción por defecto: Listar reclamos (Requisito 4)
            cargarReclamos(request, response, usuario.getId_usuario());
            
        } else if ("verDetalle".equals(accion)) {
            // Acción para ver detalles y seguimiento (Requisito 4)
            try {
                int idReclamo = Integer.parseInt(request.getParameter("idReclamo"));
                cargarDetalleReclamo(request, response, idReclamo);
            } catch (NumberFormatException e) {
                request.setAttribute("mensajeErrorGFAA", "Error: ID de reclamo no válido.");
                cargarReclamos(request, response, usuario.getId_usuario()); 
            }
            
        } else if ("registro".equals(accion)) {
             // Redirige a la vista de registro (para el link de "Nuevo Reclamo")
             cargarCategorias(request, response);
        }
    }

    // Método auxiliar para manejar el registro de reclamos (Requisito 3)
    private void handleRegistroReclamo(HttpServletRequest request, HttpServletResponse response, UsuarioGFAA usuario) 
            throws ServletException, IOException {
        
        String sIdCategoria = request.getParameter("txtCategoria");
        String descripcion = request.getParameter("txtDescripcion");
        
        if (sIdCategoria == null || descripcion == null || sIdCategoria.isEmpty() || descripcion.trim().isEmpty()) {
            request.setAttribute("mensajeErrorGFAA", "Error: Todos los campos son obligatorios.");
            cargarCategorias(request, response); 
            return;
        }
        
        try {
            int idCategoria = Integer.parseInt(sIdCategoria);

            ReclamoGFAA nuevoReclamo = new ReclamoGFAA();
            nuevoReclamo.setId_usuario(usuario.getId_usuario());
            nuevoReclamo.setId_categoria(idCategoria);
            nuevoReclamo.setDescripcion(descripcion); 
            
            boolean registrado = daoReclamoGFAA.guardarReclamo(nuevoReclamo);
            
            if (registrado) {
                request.setAttribute("mensajeExitoGFAA", "Reclamo registrado exitosamente. Estado inicial: Pendiente.");
            } else {
                request.setAttribute("mensajeErrorGFAA", "Error al registrar el reclamo. Fallo en la inserción de datos.");
            }
        } catch (NumberFormatException e) {
             request.setAttribute("mensajeErrorGFAA", "Error de validación: Categoría no válida.");
        } catch (Exception e) {
             request.setAttribute("mensajeErrorGFAA", "Error interno al procesar el reclamo: " + e.getMessage());
        }
        cargarCategorias(request, response);
    }
    
    // Método auxiliar para obtener las categorías y hacer un forward al JSP de registro
    private void cargarCategorias(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        request.setAttribute("categoriasGFAA", daoReclamoGFAA.listarCategorias());
        request.getRequestDispatcher("/Vista/cliente/registroReclamoGFAA.jsp").forward(request, response);
    }
    
    // Método auxiliar para listar reclamos y mostrar la vista de seguimiento (Requisito 4)
    private void cargarReclamos(HttpServletRequest request, HttpServletResponse response, int idUsuario) 
            throws ServletException, IOException {
        
        List<ReclamoGFAA> reclamos = daoReclamoGFAA.listarReclamosPorUsuario(idUsuario);
        request.setAttribute("listaReclamosGFAA", reclamos);
        
        // Redirigir a la vista de seguimiento
        request.getRequestDispatcher("/Vista/cliente/seguimientoReclamosGFAA.jsp").forward(request, response);
    }
    
    // Método auxiliar para ver detalles del reclamo y su historial de seguimiento (Requisito 4)
    private void cargarDetalleReclamo(HttpServletRequest request, HttpServletResponse response, int idReclamo) 
            throws ServletException, IOException {
        
        ReclamoGFAA reclamoDetalle = daoReclamoGFAA.obtenerReclamoPorId(idReclamo);
        
        if (reclamoDetalle != null) {
            List<SeguimientoGFAA> historial = daoReclamoGFAA.listarSeguimientoPorReclamo(idReclamo);
            request.setAttribute("historialSeguimientoGFAA", historial);
            request.setAttribute("reclamoDetalleGFAA", reclamoDetalle);
            request.getRequestDispatcher("/Vista/cliente/detalleReclamoGFAA.jsp").forward(request, response);
        } else {
            request.setAttribute("mensajeErrorGFAA", "Reclamo no encontrado.");
            // Volver al listado
            HttpSession session = request.getSession(false);
            UsuarioGFAA usuario = (UsuarioGFAA) session.getAttribute("usuarioLogeadoGFAA");
            cargarReclamos(request, response, usuario.getId_usuario());
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        procesarSolicitud(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        procesarSolicitud(request, response);
    }
}