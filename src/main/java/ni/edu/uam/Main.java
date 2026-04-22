package ni.edu.uam;

import ni.edu.uam.modelos.Producto;
import ni.edu.uam.servicios.ProductoServicio;

public class Main {
    public static void main(String[] args) {
        ProductoServicio productoServicio = new ProductoServicio();

        productoServicio.agregarProducto(new Producto("Cafe", 3, 40.0));
        productoServicio.agregarProducto(new Producto("Tajadas con queso", 3, 60.0));

        System.out.println("Factura");
        System.out.println(productoServicio.getProductos());
        System.out.println("Total pagar " + productoServicio.getMonto());
    }
}
