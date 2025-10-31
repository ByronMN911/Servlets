package servlet;

/*
 * Autor: Byron Melo
 * Fecha: 30/10/2025
 * Versión: 1.0
 * Descripción:
 * Esta clase define un Servlet que procesa solicitudes HTTP tipo GET
 * para recibir parámetros enviados por el cliente mediante la URL o formularios.
 *
 * Su propósito es demostrar cómo capturar valores enviados por el navegador (en este caso
 * un ID) a través del metodo getParameter(), transformarlos al tipo de dato necesario,
 * y devolver una respuesta HTML generada dinámicamente al cliente.
 *
 * Forma parte del paquete servlet y puede ser invocado desde el navegador (URL) mediante
 * la ruta definida en la anotación @WebServlet("/parametros").
 */

// Maneja errores específicos que pueden ocurrir dentro del servlet
import jakarta.servlet.ServletException;
// Permite mapear el servlet a una URL sin usar web.xml
import jakarta.servlet.annotation.WebServlet;
// Clase base que provee los métodos doGet() y doPost()
import jakarta.servlet.http.HttpServlet;
// Objeto que contiene la solicitud enviada por el cliente
import jakarta.servlet.http.HttpServletRequest;
// Objeto que representa la respuesta que enviará el servidor
import jakarta.servlet.http.HttpServletResponse;
// Excepción que puede ocurrir durante operaciones de entrada/salida
import java.io.IOException;
// Clase que permite escribir texto (por ejemplo HTML) como salida en la respuesta
import java.io.PrintWriter;

/*
 * La anotación @WebServlet se usa para registrar el servlet y definir su URL pública.
 * En este caso, el servlet será accesible en la ruta:
 * http://localhost:8080/holamundo/parametros
 */
@WebServlet("/parametros")
public class GetParametros extends HttpServlet {

    /**
     * Metodo encargado de procesar las solicitudes HTTP tipo GET.
     * Se ejecuta automáticamente cuando el cliente envía una petición GET
     * al ingresar parámetros directamente en la URL.
     *
     * @param req  objeto HttpServletRequest que contiene la solicitud del cliente
     * @param resp objeto HttpServletResponse que representa la respuesta del servidor
     * @throws ServletException si ocurre un error propio del servlet
     * @throws IOException si ocurre un error de entrada/salida al escribir la respuesta
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Establecemos el tipo de contenido que el servlet enviará como respuesta (HTML)
        resp.setContentType("text/html");

        /*
         * Capturamos el parámetro "id" enviado en la URL.
         * Los parámetros HTTP se reciben siempre como cadenas (String),
         * por lo que si necesitamos trabajar con números debemos convertirlos
         * manualmente usando métodos como Integer.parseInt().
         */

        // Recuperamos el valor del parámetro "id"
        String id = req.getParameter("id");
        // Convierte la cadena a entero
        int ide = Integer.parseInt(id);

        // Forma alternativa más compacta
        // int ide = Integer.parseInt(req.getParameter("id"));

        /*
         * Creamos un objeto PrintWriter que nos permite enviar texto al cliente
         * como parte del cuerpo de la respuesta HTTP. En este caso,
         * construiremos una página HTML mostrando el ID recibido.
         */
        PrintWriter out = resp.getWriter();

        // Generamos un documento HTML básico con el valor recibido
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<style>");
        out.println("body { font-family: Arial, sans-serif; background-color: #f0f3f5; text-align: center; padding: 40px; }");
        out.println("h2 { color: #2f3640; }");
        out.println("a { color: #0097e6; text-decoration: none; font-weight: bold; }");
        out.println("a:hover { text-decoration: underline; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h2>ID recibido: " + ide + "</h2>");
        out.println("<a href='/holamundo/index.html'>Volver al Inicio</a>");
        out.println("</body>");
        out.println("</html>");
    }
}
