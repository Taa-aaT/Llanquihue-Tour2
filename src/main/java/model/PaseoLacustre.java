package model;

public class PaseoLacustre extends ServicioTuristico {
    private String tipoEmbarcacion;

    public PaseoLacustre(String nombre, double duracionHoras, String tipoEmbarcacion){
        super (nombre, duracionHoras);
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    public String getTipoEmbarcacion() {
        return tipoEmbarcacion; }

    @Override
    public String toString() {
        return super.toString() + ", Tipo de servicio = Paseo Lacustre, "
                + "Tipo de embarcacion: " + tipoEmbarcacion + ".";}

    //SEMANA 7

    @Override
    public void mostrarInformacion() {
        System.out.println("Paseo lacustre: " + this.toString());}
}
