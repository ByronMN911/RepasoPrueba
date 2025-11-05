package servlet;
/*
* Autor: Byron Melo
* Fecha: 04/11/2025
* Versión: 1.0
* Descripción: Clase servlet que hereda de HTTPServlet para sobreescribir los metodos heredados
* doPost y doGet para el manejo de peticiones HTTP de tipo GET y POST.
* */

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/ecuacionCuadratica")
public class Servlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        //definimos el tipo de contenido que se enviará como respuesta
        res.setContentType("text/html");
        //Creamos un objeto PrintWriter para imprimir un archivo HTML
        PrintWriter out = res.getWriter();
        //Capturamos los parámetros del formulario enviado como petición
        double a = Double.parseDouble(req.getParameter("aServlet"));
        double b = Double.parseDouble(req.getParameter("bServlet"));
        double c = Double.parseDouble(req.getParameter("cServlet"));
        //Calculamos el discriminante que es lo que está dentro de la raiz cuadrada de la fórmula general
        double discriminante = b * b - 4 * a * c;

        //Imprimimos el archivo HTML a la vez que calculamos las raíces de la ecuación cuadrática
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Servlet</title>");
        //Etiqueta style para body
        out.println("<style>");
        out.println("body {font-family: Arial, sans-serif;background-color: #f5f6fa; color: #2f3640; text-align: center; padding: 40px;}");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h1>Resultado de la Ecuación Cuadrática</h1>");

        if (discriminante > 0) {
            //aplicamos la fórmula general
            double x1 = (-b + Math.sqrt(discriminante)) / (2 * a);
            double x2 = (-b - Math.sqrt(discriminante)) / (2 * a);
            out.println("<p>Las raíces son reales y diferentes</p>");
            out.println("<p>X1 = " + x1 + "</p>");
            out.println("<p>x2 = " + x2 + "</p>");
        } else if (discriminante == 0) {
            //Como el discriminante es igual a 0, la raiz cuadrada de la formula general no se toma en cuenta
            double x = -b / (2 * a);
            out.println("<p>Las raíces son reales e iguales.</p>");
            out.println("<p>x1 = x2 = " + x + "</p>");
        } else {
            //Si el discriminante es negativo quiere decir que se manejan números imaginarios
            out.println("<p>No existen raíces reales ya que el discriminante es negativo</p>");
        }

        //Hipervínculo para regresar a la página principal
        out.println("<br>");
        out.println("<a href='/ServletEjercicios/ecuacionCuadratica.html'>Volver</a>");
        out.println("</body>");
        out.println("</html>");
    }
}
