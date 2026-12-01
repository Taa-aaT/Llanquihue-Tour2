package model;

public class PaseoLacustre extends ServicioTuristico {
    private String tipoEmbarcacion;

    public PaseoLacustre(String nombre){
        super (nombre, 3);
        this.tipoEmbarcacion = tipoEmbarcacion;//revisar
    }

    public String getTipoEmbarcacion() {
        return tipoEmbarcacion; }
}
