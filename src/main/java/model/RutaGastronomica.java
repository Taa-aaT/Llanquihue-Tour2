package model;

public class RutaGastronomica extends ServicioTuristico {
    private int numeroDeParadas;

    public RutaGastronomica(String nombre){
        super (nombre, 4.5);
        this.numeroDeParadas = 7;
    }

    public int getNumeroDeParadas() {
        return numeroDeParadas;}

}
