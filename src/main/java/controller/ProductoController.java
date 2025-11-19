package controller;

import dao.ProductoDAOImpl;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import models.Producto;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.List;

@WebServlet("/ProductoController")
public class ProductoController extends HttpServlet {

    private ProductoDAOImpl productoDAO;

    @Override
    public void init(ServletConfig config) throws ServletException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conexion = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/tienda_paula", "root", ""
            );
            productoDAO = new ProductoDAOImpl(conexion);
        } catch (Exception e) {
            throw new ServletException("Error al conectar con la base de datos", e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
            List<Producto> lista = productoDAO.listarTodos();
            req.setAttribute("listaProductos", lista);
            req.getRequestDispatcher("/vistas/cliente/tienda.jsp").forward(req,resp);
        }

}