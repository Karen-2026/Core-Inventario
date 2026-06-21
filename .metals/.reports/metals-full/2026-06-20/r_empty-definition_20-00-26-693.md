error id: file://<HOME>/Documentos/Beca%20Java%20Skill%20Banco%20de%20Chile/Estudio%20JAVA/Cores/Core/Core%20Inventario/clases/ProductoElectrodomestico.java:java/lang/String#
file://<HOME>/Documentos/Beca%20Java%20Skill%20Banco%20de%20Chile/Estudio%20JAVA/Cores/Core/Core%20Inventario/clases/ProductoElectrodomestico.java
empty definition using pc, found symbol in pc: java/lang/String#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 674
uri: file://<HOME>/Documentos/Beca%20Java%20Skill%20Banco%20de%20Chile/Estudio%20JAVA/Cores/Core/Core%20Inventario/clases/ProductoElectrodomestico.java
text:
```scala
package clases;

import java.util.ArrayList;

public class ProductoElectrodomestico {
    private String nombre;
    private double precio;
    private int cantidadDisponible;
   

    private static ArrayList<ProductoElectrodomestico> inventario = new ArrayList<>();
    
    // Método para obtener el ArrayList desde otra clase
    public static ArrayList<ProductoElectrodomestico> getInventario() {
        return inventario;
        }
    




public ProductoElectrodomestico (String nombre, double precio, int cantidadDisponible){
    this.nombre = nombre;
    this.precio = precio;
    this.cantidadDisponible = cantidadDisponible;

}

inventario.add(this);

public St@@ring getNombre() {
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

```


#### Short summary: 

empty definition using pc, found symbol in pc: java/lang/String#