package model;

public class RutaGastronomica extends ServicioTuristico {
    private int numeroDeParadas;

    public RutaGastronomica(String nombre, double duracionHoras, int numeroDeParadas){
        super (nombre, duracionHoras);
        this.numeroDeParadas = numeroDeParadas;
    }

    public int getNumeroDeParadas() {
        return numeroDeParadas;}

    @Override
    public String toString() {
        return super.toString() + ", Tipo de servicio = Ruta gastronómica, "
                + " Numero de paradas: " + numeroDeParadas + ".";}

    //SEMANA 7

    @Override
    public void mostrarInformacion() {
        System.out.println("Ruta gastronómica: " + this.toString());}
}
