error id: file://<HOME>/Documentos/Beca%20Java%20Skill%20Banco%20de%20Chile/Estudio%20JAVA/Cores/Core/Core%20Inventario/Aplicacion.java:_empty_/Producto#
file://<HOME>/Documentos/Beca%20Java%20Skill%20Banco%20de%20Chile/Estudio%20JAVA/Cores/Core/Core%20Inventario/Aplicacion.java
empty definition using pc, found symbol in pc: _empty_/Producto#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 1106
uri: file://<HOME>/Documentos/Beca%20Java%20Skill%20Banco%20de%20Chile/Estudio%20JAVA/Cores/Core/Core%20Inventario/Aplicacion.java
text:
```scala
import clases.ProductoElectrodomestico;
import clases.Televisor;
import clases.ComputadoraPortatil;
import clases.TiendaElectronica;

public class Aplicacion {
    public static void main(String[] args) {
        
        Televisor televisor1 = new Televisor( "SVS", 350, 8, 49, 4);
        Televisor televisor2 = new Televisor( "MTV", 432, 12, 50, 4);
        Televisor televisor3 = new Televisor( "RCE", 1380, 3, 60, 8);
        Televisor televisor4 = new Televisor( "ERD", 763, 23,60, 8);
        ComputadoraPortatil computadoraPortatil1= new ComputadoraPortatil ("laptop1", 200, 6, "GTS1", "4", "pd32");
        ComputadoraPortatil computadoraPortatil2 = new ComputadoraPortatil ("laptop2", 3400, 1, "GTS2", "8", "sw765");
        ComputadoraPortatil computadoraPortatil3= new ComputadoraPortatil ("laptop3", 569, 31, "GTS3", "16", "sw7935");
        ComputadoraPortatil computadoraPortatil4= new ComputadoraPortatil ("laptop4", 80, 20, "GTS4", "8", "sw73265");
        

/* */

        // Crear productos
        ProductoElectrodomestico laptop = new Producto("Laptop Gamer", 1200.00, 10);
        Pro@@ducto mouse = new Producto("Mouse Inalámbrico", 45.00, 50);

        
        // Iniciar venta
        Venta ventaAna = new Venta(cliente1);

        // Realizar la venta (comprar 2 laptops)
        ventaAna.agregarProducto(laptop, 2);

        // Verificar stock restante
        System.out.println("Stock restante de " + laptop.getNombre() + ": " + laptop.getStockDisponible());
    }
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: _empty_/Producto#