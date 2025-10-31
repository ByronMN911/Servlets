package servlet;

/*
 * Autor: Byron Melo
 * Fecha: 30/10/2025
 * Versión: 1.0
 * Descripción:
 * Esta clase define un Servlet encargado de procesar solicitudes HTTP (GET y POST)
 * provenientes del cliente (normalmente un formulario web o una URL con parámetros).
 * Su propósito es recibir datos enviados por el usuario, procesarlos y generar
 * una respuesta HTML dinámica.
 *
 * metodo doGet(): responde solicitudes tipo GET, mostrando los parámetros
 * recibidos directamente desde la URL (?saludo=Hola&nombre=Byron).
 *
 * metodo doPost(): responde solicitudes tipo POST, generalmente enviadas
 * desde un formulario HTML. Aquí se realiza el procesamiento de datos enviados
 * por el usuario (como nombre, cédula, fecha de nacimiento, etc.) y se calcula
 * la edad en años, meses y días usando métodos de java.
 */

// Manejo de excepciones de entrada/salida en los métodos doGet y doPost
import java.io.IOException;
// Excepción específica de Servlets para errores del contenedor (tomcat)
import jakarta.servlet.ServletException;
// Permite mapear el Servlet a una URL específica sin usar web.xml
import jakarta.servlet.annotation.WebServlet;
// Clase base que provee los métodos doGet y doPost
import jakarta.servlet.http.HttpServlet;
// Representa la solicitud del cliente (parámetros, cabeceras, etc.)
import jakarta.servlet.http.HttpServletRequest;
// Representa la respuesta que se envía al cliente
import jakarta.servlet.http.HttpServletResponse;
// Permite escribir la salida (HTML en este caso) hacia el navegador
import java.io.PrintWriter;

// Librerías para el manejo de fechas y cálculo de edad
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;

/*
 * La anotación @WebServlet permite registrar el Servlet sin usar el archivo web.xml.
 * El valor "/holaServlet" indica la ruta o endpoint que el navegador debe invocar
 * para acceder a este Servlet (por ejemplo: http://localhost:8080/holamundo/holaServlet).
 */
@WebServlet("/holaServlet")
public class Servlet extends HttpServlet {

    /**
     * Metodo doGet gestiona las solicitudes HTTP tipo GET.
     * Se usa cuando los datos se envían en la URL como parámetros.
     *
     * @param req  objeto que representa la solicitud del cliente (contiene los parámetros enviados)
     * @param resp objeto que representa la respuesta que el servidor enviará al cliente
     * @throws ServletException si ocurre un error del servlet
     * @throws IOException si ocurre un error de entrada o salida
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Indicamos que el tipo de contenido de la respuesta será HTML
        resp.setContentType("text/html");

        // Capturamos los parámetros enviados desde la URL o formulario
        String saludo = req.getParameter("saludo");
        String nombre = req.getParameter("nombre");

        /* Ejemplo de llamada a otro servlet auxiliar (GetParametros) que también procesa la solicitud
         * en este caso para capturar el parámetro id que ingresamos en la url definida en index.
         */
        GetParametros getParametros = new GetParametros();


        // Objeto PrintWriter permite generar la respuesta HTML hacia el cliente
        PrintWriter out = resp.getWriter();

        /* Generamos un documento HTML con los datos recibidos y agregamos estilos con la etiqueta
        <style>, de modo que el HTML Dinámico enviado como respuesta tenga estilos propios
        */
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Respuesta del Servlet</title>");
        out.println("<style>");
        out.println("body { font-family: Arial, sans-serif; background-color: #f5f6fa; color: #2f3640; text-align: center; padding: 40px; }");
        out.println("h1 { color: #273c75; }");
        out.println("h2 { color: #40739e; }");
        out.println(".card { background: white; padding: 20px; border-radius: 10px; box-shadow: 0 0 10px rgba(0,0,0,0.1); display: inline-block; }");
        out.println("a { display: inline-block; margin-top: 20px; color: #0097e6; text-decoration: none; font-weight: bold; }");
        out.println("a:hover { text-decoration: underline; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='card'>");
        out.println("<h1>Respuesta desde el Servlet</h1>");
        out.println("<h2>Saludo: " + saludo + "</h2>");
        out.println("<h2>Nombre: " + nombre + "</h2>");
        /*Utilizamos el metodo doGet de mi Servlet llamado objeto de tipo GetParametros
        El metodo de dicha clase captura el parámetro id que envíamos desde la URL del
        navegador y se imprime el valor del parámetro en un archivo HTML dinámico.
         */
        /*Los estilos se aplican también al HTML Dinámico que se envía desde el otro Servlet
        llamado GetParametros, este HTML lo usamos aquí en este otro servlet llamando al
        metodo doGet*/
        getParametros.doGet(req, resp);
        out.println("<a href='/holamundo/index.html'>Volver al inicio</a>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }

    /**
     * Metodo que gestiona las solicitudes HTTP tipo POST.
     * Se utiliza para procesar el formulario enviado por el usuario, este formulario
     * se creó en el archivo Index.html
     *
     * @param req  objeto que representa la solicitud del cliente (contiene los datos enviados)
     * @param resp objeto que representa la respuesta que el servidor enviará al cliente
     * @throws ServletException si ocurre un error del servlet
     * @throws IOException si ocurre un error de entrada/salida
     */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Establecemos el tipo de contenido de la respuesta
        resp.setContentType("text/html");

        // Recuperamos los valores de los campos del formulario mediante getParameter()
        String nombreU = req.getParameter("nombreU");
        String apellidoU = req.getParameter("apellidoU");
        String direccionU = req.getParameter("direccionU");
        String cedulaU = req.getParameter("cedulaU");

        // Capturamos y procesamos la fecha de nacimiento
        String fechaNacimientoU = req.getParameter("fechaNacimientoU");

        // Formateamos la cadena de texto a un objeto LocalDate según el patrón recibido del formulario
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate fechaNacimientoFormateada = LocalDate.parse(fechaNacimientoU, fmt);

        // Obtenemos la fecha actual para calcular la edad
        LocalDate fechaActual = LocalDate.now();

        // Calculamos el período entre la fecha de nacimiento y la fecha actual
        Period periodo = Period.between(fechaNacimientoFormateada, fechaActual);
        int años = periodo.getYears();
        int meses = periodo.getMonths();
        int dias = periodo.getDays();

        // Creamos el objeto PrintWriter para escribir la respuesta al cliente
        PrintWriter out = resp.getWriter();

        /* Generamos un documento HTML con los datos recibidos y agregamos estilos con la etiqueta
        <style>, de modo que el HTML Dinámico enviado como respuesta tenga estilos propios
        */
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Datos del Usuario</title>");
        out.println("<style>");
        out.println("body { font-family: Arial, sans-serif; background-color: #f0f3f5; text-align: center; padding: 40px; }");
        out.println(".card { background: #fff; padding: 25px; border-radius: 12px; display: inline-block; box-shadow: 0 4px 12px rgba(0,0,0,0.1); }");
        out.println("h2 { color: #2f3640; }");
        out.println("p { font-size: 18px; color: #353b48; }");
        out.println("a { color: #0097e6; text-decoration: none; font-weight: bold; }");
        out.println("a:hover { text-decoration: underline; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='card'>");
        out.println("<h2>Datos del Usuario</h2>");
        out.println("<p><strong>Nombre:</strong> " + nombreU + " " + apellidoU + "</p>");
        out.println("<p><strong>Dirección:</strong> " + direccionU + "</p>");
        out.println("<p><strong>Cédula:</strong> " + cedulaU + "</p>");
        out.println("<p><strong>Fecha de Nacimiento:</strong> " + fechaNacimientoU + "</p>");
        out.println("<p><strong>Edad:</strong> " + años + " años, " + meses+ " meses, " + dias + " días.</p>");
        out.println("<a href='/holamundo/index.html'>Volver al Inicio</a>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");

    }
}
