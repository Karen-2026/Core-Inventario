error id: file://<HOME>/Documentos/Beca%20Java%20Skill%20Banco%20de%20Chile/Estudio%20JAVA/Cores/Core/Core%20Inventario/Aplicacion.java:clases/Televisor#
file://<HOME>/Documentos/Beca%20Java%20Skill%20Banco%20de%20Chile/Estudio%20JAVA/Cores/Core/Core%20Inventario/Aplicacion.java
empty definition using pc, found symbol in pc: clases/Televisor#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 327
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
        Televisor televisor2 = new Televisor@@( "MTV", 432, 12, 50, 4);
        Televisor televisor3 = new Televisor( "RCE", 1380, 3, 60, 8);
        Televisor televisor4 = new Televisor( "ERD", 763, 23,60, 8);
        ComputadoraPortatil computadoraPortatil1= new ComputadoraPortatil ("laptop1", 200, 6, "GTS1", "4", "pd32");
        ComputadoraPortatil computadoraPortatil2 = new ComputadoraPortatil ("laptop2", 3400, 1, "GTS2", "8", "sw765");
        ComputadoraPortatil computadoraPortatil3= new ComputadoraPortatil ("laptop3", 569, 31, "GTS3", "16", "sw7935");
        ComputadoraPortatil computadoraPortatil4= new ComputadoraPortatil ("laptop4", 80, 20, "GTS4", "8", "sw73265");
        
        System.out.println(televisor1);
        System.out.println(televisor2);
        System.out.println(televisor3);
        System.out.println(televisor4);
        System.out.println(computadoraPortatil1);
        System.out.println(computadoraPortatil2);
        System.out.println(computadoraPortatil3);
        System.out.println(computadoraPortatil4);

    TiendaElectronica.mostrarInventario();

        TiendaElectronica. venta(televisor1, 1);
        TiendaElectronica. venta(computadoraPortatil3, 2);

        
        
        }
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: clases/Televisor#