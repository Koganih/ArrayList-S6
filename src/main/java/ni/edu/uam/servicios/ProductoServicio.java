package ni.edu.uam.servicios;

import ni.edu.uam.modelos.Producto;
import ni.edu.uam.interfaces.ProductoInterface;
import java.util.ArrayList;
import java.util.List;

public class ProductoServicio implements ProductoInterface {
    private List<Producto> productos;

    public ProductoServicio() {
        this.productos = new ArrayList<>();
    }

    @Override
    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    @Override
    public List<Producto> getProductos() {
        return productos;
    }

    @Override
    public double getMonto() {
        double total = 0;
        for (Producto p : productos) {
            total += p.getCantidad() * p.getPrecio();
        }
        return total;
    }

    public String getFactura() {
        if (productos.isEmpty()) {
            return "No hay productos en la factura.";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("===== FACTURA =====\n");
        for (Producto p : productos) {
            sb.append("Producto: ").append(p.getNombre()).append("\n");
            sb.append("Precio unitario: C$ ").append(p.getPrecio()).append("\n");
            sb.append("Cantidad: ").append(p.getCantidad()).append("\n");
            double subtotal = p.getCantidad() * p.getPrecio();
            sb.append("Subtotal: C$ ").append(subtotal).append("\n");
            sb.append("-------------------\n");
        }
        sb.append("TOTAL A PAGAR: C$ ").append(getMonto()).append("\n");
        sb.append("===================");
        return sb.toString();
    }
}