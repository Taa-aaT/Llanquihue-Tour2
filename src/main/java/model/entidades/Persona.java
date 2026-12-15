package model.entidades;
public abstract class Persona {

    private final String nombre;
    private final String rut;
    //Direccion como atributo :3 para relacion de composicion
    private final Direccion direccion;

    public Persona(String nombre, String rut, Direccion direccion) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }

        if (rut == null || !rut.matches("[0-9]+-[0-9kK]")) {
            throw new IllegalArgumentException("RUT inválido.");
        }

        if (direccion == null) {
            throw new IllegalArgumentException("La direccion no puede estar vacia");
        }

        this.nombre = nombre.trim();
        this.rut = rut.trim();
        this.direccion = direccion;
    }

    public String getNombre() {
        return nombre;}

    public String getRut() {
        return rut;}

    public Direccion getDireccion() {
        return direccion;}

    @Override
    public String toString() {
        return "Nombre: " + nombre
                + ", RUT: " + rut
                + ", Dirección: " + direccion;
    }
}