package model.entidades;

public abstract class RecursoAgencia {

    private final String nombre;
    private final String tipoRecurso;

    public RecursoAgencia(String nombre, String tipoRecurso){
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");}

        if (tipoRecurso == null || tipoRecurso.isBlank()) {
            throw new IllegalArgumentException("El tipo de recurso no puede estar vacío.");}

        this.nombre = nombre.trim();
        this.tipoRecurso = tipoRecurso.trim();
    }

    public String getNombre() {
        return nombre;
    }

    public String getTipoRecurso() {
        return tipoRecurso;
    }
    @Override
    public String toString(){
        return "Nombre: " + nombre
                + ", Tipo de Recurso: "+ tipoRecurso;
    }
}
