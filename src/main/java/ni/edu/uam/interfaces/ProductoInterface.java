package ni.edu.uam.interfaces;

import ni.edu.uam.modelos.Producto;
import java.util.List;

public interface ProductoInterface {
    void agregarProducto(Producto producto);
    List<Producto> getProductos();   // Cambiado de String a List<Producto>
    double getMonto();
}