package ni.edu.uam.interfaces;

import ni.edu.uam.modelos.Producto;

public interface ProductoInterface {
    void agregarProducto(Producto producto);

    String getProductos();

    double getMonto();
}
