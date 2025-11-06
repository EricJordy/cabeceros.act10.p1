package servlet;

/*
 * autor: Eric Campoverde
 * Fecha y versión: 05/11/2025  Versión: 1.0
 * Descripción: Servlet que lee información del HttpServletRequest (método, URI, URL,
 * context-path, servlet-path, IP, puerto y cabeceras) y la imprime como HTML.
 */

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Enumeration;

// Mapeo del servlet: atenderá peticiones GET a /cabeceros-request
@WebServlet("/cabeceros-request")
public class CabecerasHttpRequestServlet extends HttpServlet {

    // Sobrescribimos el método GET para responder a peticiones HTTP de tipo GET
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        // Leemos el método HTTP usado por el cliente (GET, POST)
        String metodoHttp = req.getMethod();
        // Obtenemos la URI solicitada
        String requestURI = req.getRequestURI().toString();
        // Obtenemos la URL completa solicitada
        String requestURL = req.getRequestURL().toString();
        // Context path de la aplicación
        String contextPath = req.getContextPath();
        // Ruta del servlet que atiende esta petición
        String servletPath = req.getServletPath();
        // Dirección IP del cliente que hizo la petición
        String ip = req.getRemoteAddr();
        // Puerto del servidor que atiende la petición
        int port = req.getServerPort();

        // Abrimos el escritor de la respuesta dentro de un try para que se cierre automáticamente al finalizar
        try (PrintWriter out = resp.getWriter()) {
            //generar plantilla
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
                out.println("<title>Manejo de cabeceros</title>");
            out.println("</head>");
            out.println("<body>");
                out.println("<h1>Manejo de cabeceros</h1>");
                out.println("<ul>");
                    out.println("<li>Obteniendo el método de petición: " + metodoHttp + "</li>");
                    out.println("<li>Obtniendo la URI: " + requestURI + "</li>");
                    out.println("<li>Obteniendo la URL: " + requestURL + "</li>");
                    out.println("<li>Obteniendo el contexto: " + contextPath + "</li>");
                    out.println("<li>Obteniendo el servlet; "+ servletPath + "</li>");
                    out.println("<li>Obteniendo la ip: " + ip + "</li>");
                    out.println("<li>Obteniendo el port: " + port + "</li>");
                    Enumeration<String> headersNames = req.getHeaderNames();
                    while(headersNames.hasMoreElements()) {
                        String cabecera = headersNames.nextElement();
                        out.println("<li>" + cabecera + " : " + req.getHeader(cabecera) + "</li>");
                    }

                out.println("</ul>");
            out.println("</body>");
            out.println("</html>");
        }

    }
}
