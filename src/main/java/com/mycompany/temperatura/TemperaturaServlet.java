/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.mycompany.temperatura;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;



@WebServlet(name = "TemperaturaServlet", urlPatterns = {"/TemperaturaServlet"})
public class TemperaturaServlet extends HttpServlet {

    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
       
        response.setContentType("text/html;charset=UTF-8");
        
        
        String txtTemperatura = request.getParameter("temperatura");
        String tipoConversion = request.getParameter("tipoConversion");
        
        
        double valorIngresado = 0.0;
        double resultadoFinal = 0.0;
        String mensaje = "";

       
        if (txtTemperatura != null && !txtTemperatura.isEmpty()) {
            valorIngresado = Double.parseDouble(txtTemperatura);
        }

       
        resultadoFinal = ConversorTemperatura.realizarConversion(valorIngresado, tipoConversion);

        
        switch (tipoConversion) {
            case "C_F":
                mensaje = valorIngresado + " °Celsius equivalen a " + String.format("%.2f", resultadoFinal) + " °Fahrenheit.";
                break;
            case "F_C":
                mensaje = valorIngresado + " °Fahrenheit equivalen a " + String.format("%.2f", resultadoFinal) + " °Celsius.";
                break;
            case "C_K":
                mensaje = valorIngresado + " °Celsius equivalen a " + String.format("%.2f", resultadoFinal) + " Kelvin.";
                break;
            case "K_C":
                mensaje = valorIngresado + " Kelvin equivalen a " + String.format("%.2f", resultadoFinal) + " °Celsius.";
                break;
            default:
                mensaje = "Conversión no válida.";
        }

        
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Resultado de la Conversión</title>");
            out.println("<style>body{font-family:Arial; margin:40px;} .box{border:1px solid #ccc; padding:20px; background:#f9f9f9;}</style>");
            out.println("</head>");
            out.println("<body>");
            out.println("<div class='box'>");
            out.println("<h2>Resultado del Cálculo</h2>");
            out.println("<p><strong>" + mensaje + "</strong></p>");
            out.println("<br><a href='temperaturas.html'>Realizar otra conversión</a>");
            out.println("</div>");
            out.println("</body>");
            out.println("</html>");
        }
    }
}