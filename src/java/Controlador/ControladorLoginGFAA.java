/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

/**
 *
 * @author HP
 */
import Modelo.UsuarioGFAA;
import ModeloDAO.UsuarioDAOGFAA;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet(name = "ControladorLoginGFAA", urlPatterns = {"/LoginGFAA"})
public class ControladorLoginGFAA extends HttpServlet {

    UsuarioDAOGFAA daoGFAA = new UsuarioDAOGFAA();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String accion = request.getParameter("accion");
        if (accion.equals("Ingresar")) {
            
            HttpSession session = request.getSession();
            String captchaSesion = (String) session.getAttribute("captchaCorrectoGFAA");
            String captchaUsuario = request.getParameter("txtCaptcha");

            // ************** VALIDACIÓN DEL CAPTCHA **************
            if (captchaSesion == null || captchaUsuario == null || !captchaUsuario.equalsIgnoreCase(captchaSesion)) {
                request.setAttribute("mensajeGFAA", "Error: El código CAPTCHA es incorrecto.");
                request.getRequestDispatcher("index.jsp").forward(request, response);
                return; // Detiene la ejecución si el CAPTCHA es incorrecto
            }
            // ************** FIN DE LA VALIDACIÓN DEL CAPTCHA **************
            
            // Si el CAPTCHA es correcto, procede con la validación de credenciales
            
            String email = request.getParameter("txtEmail");
            String password = request.getParameter("txtPassword");
            
            // Se eliminó la obtención de ipCliente
            
            // Llama al DAO sin el parámetro IP
            UsuarioGFAA uGFAA = daoGFAA.validar(email, password); 
            
            if (uGFAA != null) {
                // Login Exitoso: Crear Sesión y Redirigir según rol (Requisito 2)
                session.setAttribute("usuarioLogeadoGFAA", uGFAA);
                session.setAttribute("rolGFAA", uGFAA.getRolGFAA().getNombre_rol());
                
                // Limpiar el CAPTCHA de la sesión inmediatamente después de un intento exitoso
                session.removeAttribute("captchaCorrectoGFAA"); 

                if (uGFAA.getRolGFAA().getNombre_rol().equals("Administrador")) {
                    response.sendRedirect("Vista/administrador/panelAdminGFAA.jsp"); 
                } else {
                    response.sendRedirect("Vista/cliente/registroReclamoGFAA.jsp");
                }
            } else {
                // Login Fallido (credenciales incorrectas)
                request.setAttribute("mensajeGFAA", "Credenciales no válidas.");
                request.getRequestDispatcher("index.jsp").forward(request, response);
            }
        } else {
            request.getRequestDispatcher("index.jsp").forward(request, response);
        }
    }
}