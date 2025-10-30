/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

/**
 *
 * @author HP
 */

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Random;
import javax.imageio.ImageIO;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet(name = "ControladorCaptchaGFAA", urlPatterns = {"/CaptchaGFAA"})
public class ControladorCaptchaGFAA extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. Configuración de la imagen del CAPTCHA
        int width = 150;
        int height = 50;
        BufferedImage bufferedImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2d = bufferedImage.createGraphics();
        
        // Colores y fuente
        Font font = new Font("Georgia", Font.BOLD, 24);
        g2d.setFont(font);
        g2d.setColor(Color.WHITE);
        g2d.fillRect(0, 0, width, height); // Fondo
        g2d.setColor(Color.BLACK); // Color del texto
        
        // 2. Generar el texto aleatorio (4 a 6 caracteres)
        String characters = "abcdefghijklmnopqrstuvwxyz0123456789";
        int length = 5; 
        Random random = new Random();
        StringBuilder captchaText = new StringBuilder();
        for (int i = 0; i < length; i++) {
            captchaText.append(characters.charAt(random.nextInt(characters.length())));
        }
        
        String finalCaptcha = captchaText.toString();

        // 3. Almacenar el valor en la sesión para su posterior validación
        HttpSession session = request.getSession();
        session.setAttribute("captchaCorrectoGFAA", finalCaptcha);

        // 4. Dibujar el texto en la imagen
        int x = 10;
        int y = 35;
        g2d.drawString(finalCaptcha, x, y);
        
        // Opcional: Añadir ruido a la imagen (líneas, puntos) para dificultar la lectura por bots
        for (int i = 0; i < 6; i++) {
            g2d.setColor(new Color(random.nextInt(255), random.nextInt(255), random.nextInt(255)));
            g2d.drawLine(random.nextInt(width), random.nextInt(height), 
                         random.nextInt(width), random.nextInt(height));
        }
        
        g2d.dispose();

        // 5. Enviar la imagen como respuesta
        response.setContentType("image/jpeg");
        try (OutputStream os = response.getOutputStream()) {
            ImageIO.write(bufferedImage, "jpeg", os);
        }
    }
}