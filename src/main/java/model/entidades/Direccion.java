package model.entidades;

public class Direccion {

    private final String calle;
    private final String numero;
    private final String comuna;

    public  Direccion(String calle, String numero,String comuna){
        if (calle == null || calle.isBlank()) {
            throw new IllegalArgumentException("La calle no puede estar vacía.");}

        if (numero == null || numero.isBlank()) {
            throw new IllegalArgumentException("El número no puede estar vacío.");}

        if (comuna == null || comuna.isBlank()) {
            throw new IllegalArgumentException("La comuna no puede estar vacía.");}

        this.calle = calle.trim();
        this.numero = numero.trim();
        this.comuna = comuna.trim();
    }

    public String getCalle() {
        return calle;}

    public String getNumero() {
        return numero;}

    public String getComuna() {
        return comuna;}

    @Override
    public String toString() {
        return "Direccion {" +
                " Calle = '" + calle + '\'' +
                ", Numero = '" + numero + '\'' +
                ", Comuna = '" + comuna + '\'' +
                '}';
    }
}
