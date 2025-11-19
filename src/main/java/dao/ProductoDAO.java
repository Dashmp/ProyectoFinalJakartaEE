package dao;

import models.Producto;
import java.util.List;

public interface ProductoDAO {
    List<Producto> listarTodos();
    Producto obtenerPorId(int idProducto);
    void agregar(Producto producto);
    void actualizar(Producto producto);
    void eliminar(int idProducto);
}