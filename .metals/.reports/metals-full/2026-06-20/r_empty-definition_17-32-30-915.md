error id: file://<HOME>/Documentos/Beca%20Java%20Skill%20Banco%20de%20Chile/Estudio%20JAVA/Cores/Core/Core%20Inventario/clases/TiendaElectronica.java:clases/ProductoElectrodomestico#
file://<HOME>/Documentos/Beca%20Java%20Skill%20Banco%20de%20Chile/Estudio%20JAVA/Cores/Core/Core%20Inventario/clases/TiendaElectronica.java
empty definition using pc, found symbol in pc: clases/ProductoElectrodomestico#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 657
uri: file://<HOME>/Documentos/Beca%20Java%20Skill%20Banco%20de%20Chile/Estudio%20JAVA/Cores/Core/Core%20Inventario/clases/TiendaElectronica.java
text:
```scala
package clases;

import java.util.ArrayList;

public class TiendaElectronica {

    public static ArrayList<ProductoElectrodomestico> inventario=new ArrayList<>();

    /*public TiendaElectronica () {
        this.inventario =new ArrayList<>();
    }*/
 
        public void agregarProducto (ProductoElectrodomestico producto){
        inventario.add (producto);
        }

    public void mostrarInventario(){
        System.out.println("Productos Disponibles");
        for (ProductoElectrodomestico producto : inventario) {
            producto.mostrarInformacion ();
    }

    }

       public void buscarProducto(String nombre) {
    for (ProductoElec@@trodomestico producto : inventario) {
        if (producto.getNombre() .equalsIgnoreCase(nombre)) {
            System.out.println(producto);
            
            }
        }
    }


    

     
            
            
       
        
         public void venta(ProductoElectrodomestico producto, int cantidad) {
        // 1. Validar que haya stock suficiente antes de procesar
        if (producto.getCantidadDisponible() >= cantidad) {
            // 2. Reducir el stock del producto
            producto.reducirCantidad(cantidad);
            System.out.println("Venta exitosa");

}
}
    }
```


#### Short summary: 

empty definition using pc, found symbol in pc: clases/ProductoElectrodomestico#