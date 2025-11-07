package servlet;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import models.Producto;
import service.ProductoService;
import service.ProductoServiceImplement;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/productojson")
public class ProductoJsonServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 1. Obtenemos el servicio y la lista de productos
        ProductoService service = new ProductoServiceImplement();
        List<Producto> productos = service.listar();

        // 2. Creamos un ObjectMapper de Jackson
        ObjectMapper mapper = new ObjectMapper();

        // 3. Configuramos la respuesta como JSON
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        // 4. Escribimos el JSON directamente en la respuesta
        try (PrintWriter out = resp.getWriter()) {
            // mapper.writeValue convierte la lista de Java a un string JSON
            out.print(mapper.writeValueAsString(productos));
        }
    }
}