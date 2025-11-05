package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/numeroPerfecto")
public class numeroPerfecto extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        //capturamos el número ingresado por el usuario
        double num = Double.parseDouble(req.getParameter("numUsuario"));
        //variable de acumulación
        int suma = 0;

        //Un número es perfecto si la suma de sus divisores propios es igual al número en sí.
        for (int i = 1; i < num; i++) {
            if (num % i == 0) suma += i;
        }

        boolean esPerfecto = (suma == num);

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Servlet numeroPerfecto</title>");
        out.println("<style>");
        out.println("body {font-family: Arial, sans-serif;background-color: #f5f6fa; color: #2f3640; text-align: center; padding: 40px;}");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h2>Número Perfecto</h2>");
        out.println("<p> El número " + num + (esPerfecto ? "es perfecto" : " no es perfecto </p>"));
        out.println("<a href='/ServletEjercicios/index.html'>Volver</a>");
        out.println("</body>");
        out.println("</html>");
    }

}
