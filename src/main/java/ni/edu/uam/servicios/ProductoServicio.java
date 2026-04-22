package ni.edu.uam.servicios;

import java.util.ArrayList;
import java.util.List;
import ni.edu.uam.interfaces.ProductoInterface;
import ni.edu.uam.modelos.Producto;

public class ProductoServicio implements ProductoInterface {
    private final List<Producto> productos = new ArrayList<>();

    @Override
    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    @Override
    public String getProductos() {
        StringBuilder resultado = new StringBuilder();
        for (Producto producto : productos) {
            resultado.append(producto).append(System.lineSeparator());
        }
        return resultado.toString();
    }

    @Override
    public double getMonto() {
        double total = 0;
        for (Producto producto : productos) {
            total += producto.getCantidad() * producto.getPrecio();
        }
        return total;
    }
}
