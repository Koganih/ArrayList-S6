package ni.edu.uam;

import ni.edu.uam.modelos.Producto;
import ni.edu.uam.servicios.ProductoServicio;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        ProductoServicio productoServicio = new ProductoServicio();
        String menu = "UAM Coffee\n1. Agregar producto\n2. Ver factura\n3. Salir\nOpción: ";
        String opcion;

        do {
            opcion = JOptionPane.showInputDialog(null, menu);
            if (opcion == null) { // Si el usuario cancela, salimos
                opcion = "3";
            }

            switch (opcion) {
                case "1":
                    try {
                        String nombre = JOptionPane.showInputDialog(null, "Ingrese el nombre del producto");
                        if (nombre == null || nombre.trim().isEmpty()) {
                            JOptionPane.showMessageDialog(null, "Nombre no válido");
                            break;
                        }
                        String precioStr = JOptionPane.showInputDialog(null, "Ingrese el precio del producto");
                        double precio = Double.parseDouble(precioStr);
                        String cantidadStr = JOptionPane.showInputDialog(null, "Ingrese la cantidad del producto");
                        int cantidad = Integer.parseInt(cantidadStr);

                        Producto producto = new Producto(nombre, cantidad, precio);
                        productoServicio.agregarProducto(producto);
                        JOptionPane.showMessageDialog(null, "Producto agregado correctamente");
                    } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(null, "Error: precio o cantidad inválidos");
                    }
                    break;

                case "2":
                    String factura = productoServicio.getFactura();
                    JOptionPane.showMessageDialog(null, factura);
                    break;

                case "3":
                    JOptionPane.showMessageDialog(null, "Gracias por su compra");
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Opción inválida, intente de nuevo");
                    break;
            }
        } while (!opcion.equals("3"));
    }
}