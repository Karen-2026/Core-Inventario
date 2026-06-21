package clases;

import java.util.ArrayList;

public class ProductoElectrodomestico {
    private String nombre;
    private double precio;
    private int cantidadDisponible;
   

    private static ArrayList<ProductoElectrodomestico> inventario = new ArrayList<>();
    
    public static ArrayList<ProductoElectrodomestico> getInventario() {
        return inventario;
    }
    
    public ProductoElectrodomestico (String nombre, double precio, int cantidadDisponible){
    this.nombre = nombre;
    this.precio = precio;
    this.cantidadDisponible = cantidadDisponible;
    inventario.add(this);
    }

    public String getNombre() {
        return nombre;
    }


    public void setNombre(String nombre) {
        this.nombre = nombre;
    }


    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getCantidadDisponible() {
        return cantidadDisponible;
    }

    public void setCantidadDisponible(int cantidadDisponible) {
        this.cantidadDisponible = cantidadDisponible;
    }

    @Override
    public String toString(){
        return "Nombre: " + nombre + ", Precio: " + precio + ",Cantidad Disponible: " + cantidadDisponible;
    }


    public void mostrarInformacion(){
       System.out.println("Nombre: " + this.nombre + ", Precio: " + this.precio + ",Cantidad Disponible: " + this.cantidadDisponible);
    }

    public void reducirCantidad(int cantidad) {
        if (cantidad <= this.cantidadDisponible) {
            this.cantidadDisponible -= cantidad;
        } else {
			System.out.println("\nProducto agotado");
        }
    }
}
