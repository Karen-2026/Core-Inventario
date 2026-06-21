package clases;

public class ComputadoraPortatil extends ProductoElectrodomestico {
    private String marca;
    private String memoriaRam;
    private String numeroSerie;
  
 public ComputadoraPortatil (String nombre, double precio, int cantidadDisponible, String marca, String memoriaRam, String numeroSerie){
        super(nombre, precio, cantidadDisponible);
        this.marca = marca;
        this.memoriaRam = memoriaRam;
        this.numeroSerie = numeroSerie;
}

 public String getMarca() {
    return marca;
 }

 public void setMarca(String marca) {
    this.marca = marca;
 }

 public String getMemoriaRam() {
    return memoriaRam;
 }

 public void setMemoriaRam(String memoriaRam) {
    this.memoriaRam = memoriaRam;
 }

 public String getNumeroSerie() {
    return numeroSerie;
 }

 public void setNumeroSerie(String numeroSerie) {
    this.numeroSerie = numeroSerie;
 }

 @Override
    public String toString(){
        return "Computadora Portatil: " + super.toString() + "Marca:" + marca + "Memoria RAM: " + memoriaRam + "Numero Serie: " + numeroSerie;
}

}