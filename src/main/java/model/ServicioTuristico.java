package model;
//1:27:00 clase por ver
public class ServicioTuristico {

    private final String nombre;
    private final double duracionHoras;

    public ServicioTuristico() {
        this.nombre = "sin nombre";
        this.duracionHoras = 0;
    }

    public ServicioTuristico(String nombre, double duracionHoras){
        this.nombre = nombre;
        this.duracionHoras = duracionHoras;
    }

    public String getNombre() {
        return nombre;}

    public double getDuracionHoras() {
        return duracionHoras;}

    @Override
    public String toString() {
        return "Servicio Turistico: " +
                "Nombre = '" + nombre + '\'' +
                ", Duracion en horas=" + duracionHoras;
    }

    //SEMANA 7

    public void mostrarInformacion(){
        System.out.println("Servicio turistico: " + this.toString());}
}
