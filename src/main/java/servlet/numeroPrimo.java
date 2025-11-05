package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/numeroPrimo")
public class numeroPrimo extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException{
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        //Capturamos y parseamos el número del formulario enviado en la petición
        double num = Double.parseDouble(req.getParameter("numUsuario"));
        //Bandera para saber si es primo o no
        boolean esPrimo = true;

        /*
        * Un número es primo solo si es divisible para 1 y para si mismo, si el número
        * al dividirse para otros números tiene como resultado de la división un residuo
        * de 0, ese número no es primo.
        */
        if (num <= 1) {
            esPrimo = false;
        } else {
            for (int i = 2; i <= Math.sqrt(num); i++) {
                if (num % i == 0) {
                    esPrimo = false;
                    break;
                }
            }
        }

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Servlet numeroPrimo</title>");
        out.println("<style>");
        out.println("body {font-family: Arial, sans-serif;background-color: #f5f6fa; color: #2f3640; text-align: center; padding: 40px;}");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h2>Verificar Número Primo</h2>");
        if (esPrimo){
            out.println("<p>El número " + num + " es primo </p>");
        } else {
            out.println("<p>El número " + num + " no es primo </p>");
        }
        out.println("<a href='/ServletEjercicios/index.html'>Volver</a>");
        out.println("</body>");
    }
}
