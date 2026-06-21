package clases;

import java.util.ArrayList;

public class TiendaElectronica {

    
    public static void mostrarInventario() {
        System.out.println("Productos Disponibles"); 
            ArrayList<ProductoElectrodomestico> inventarioRecibido = ProductoElectrodomestico.getInventario(); 
                for (ProductoElectrodomestico producto : inventarioRecibido) { 
                    producto.mostrarInformacion();
                }
    }
  
    public void buscarProducto (ArrayList<ProductoElectrodomestico> inventarioRecibido, String nombreBuscado) { 
        for (ProductoElectrodomestico producto : inventarioRecibido) { 
            if (producto.getNombre() .equalsIgnoreCase(nombreBuscado)) {
                System.out.println(producto);
            }
            System.out.println("Producto no disponible."); 
        }
    }

    public static void venta(ProductoElectrodomestico nombre, int cantidad) {
        if (nombre.getCantidadDisponible() >= cantidad) {
            nombre.reducirCantidad(cantidad);
                System.out.println("Venta exitosa");
        }
    }
}


    