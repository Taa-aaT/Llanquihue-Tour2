package model;
//1:27:00 clase por ver
public class ServicioTuristico {

    private final String nombre;
    private final double duracionHoras;

    public ServicioTuristico(String nombre, double duracionHoras) {
        if (nombre == null || nombre.isBlank()){
            throw new IllegalArgumentException("El nombre no puede estar vacío.");}
        if (duracionHoras <= 0) {
            throw new IllegalArgumentException("La duracion en horas debe ser mayor a 0");}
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
