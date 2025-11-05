package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/rangoPrimo")
public class rangoPrimo extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        //Capturamos y parseamos el rango de números enviado por el usuario a través del formulario
        int inicio = Integer.parseInt(req.getParameter("rango1"));
        int fin = Integer.parseInt(req.getParameter("rango2"));

        //Imprimimos el HTML Dinámico con el objeto PrintWriter
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Números Primos en un Rango Dado</title>");
        out.println("<style>");
        out.println("body {font-family: Arial, sans-serif;background-color: #f5f6fa; color: #2f3640; text-align: center; padding: 40px;}");
        out.println("</style>");
        out.println("<body>");
        //Iteramos, evaluamos e imprimimos los resultados de los números primos en el HTML dinámico
        out.println("<h1>Números Primos entre " + inicio + " y " + fin + "</h1>");
        out.println("<p>");

        for (int n = inicio; n <= fin; n++) {
            /*Utilizamos el metodo esPrimo para evaluar de forma individual si un número es primo
             *En cada iteración si el metodo esPrimo retorna True se imprime el número con una coma
             *y espacio en blanco para mantener una impresión legible de los resultados.
             */

            if (esPrimo(n)) out.println(n + ", ");
        }

        out.println("</p>");
        out.println("<a href='/ServletEjercicios/index.html'>Volver</a>");
        out.println("</head>");
        out.println("</body>");
        out.println("</html>");
    }

    /*Metodo privado que retorna un valor booleano que define si un número es primo o no
     *@param numero Es un número que será evaluado en un bucle para saber si es primo
     */
    private boolean esPrimo(int numero) {
        if (numero <= 1) return false;
        for (int i = 2; i <= Math.sqrt(numero); i++) {
            if (numero % i == 0) return false;
        }
        return true;
    }
}
