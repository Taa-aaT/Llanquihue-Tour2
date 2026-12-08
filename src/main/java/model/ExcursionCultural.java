package model;

public class ExcursionCultural extends ServicioTuristico {
    private String lugarHistorico;

    public ExcursionCultural(String nombre, double duracionHoras, String lugarHistorico){
        super(nombre, duracionHoras);
        this.lugarHistorico = lugarHistorico;
    }

    public String getLugarHistorico() {
        return lugarHistorico;}

    @Override
    public String toString() {
        return super.toString() + ", Tipo de servicio = Excursion Cultural, "
                + "Lugar Historico: " + lugarHistorico;}


    //SEMANA 7

    @Override
    public void mostrarInformacion() {
        System.out.println("Excursión cultural: " + this.toString());}
}
