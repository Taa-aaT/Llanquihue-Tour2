package model;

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
        return "ServicioTuristico{" +
                "Nombre = '" + nombre + '\'' +
                ", Duracion en horas=" + duracionHoras +
                '}';
    }
}
