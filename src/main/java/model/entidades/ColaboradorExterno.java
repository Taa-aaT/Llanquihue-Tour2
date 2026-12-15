package model.entidades;

import model.Registrable;

public class ColaboradorExterno extends RecursoAgencia implements Registrable {

    private final String rut;
    private final String servicioOfrecido;

    public ColaboradorExterno(String nombre, String tipoRecurso, String rut, String servicioOfrecido) {
        super(nombre, tipoRecurso);

        if (rut == null || !rut.matches("[0-9]+-[0-9kK]")) {
            throw new IllegalArgumentException("RUT inválido.");}

        if (servicioOfrecido == null || servicioOfrecido.isBlank()) {
            throw new IllegalArgumentException("El servicio ofrecido no puede estar vacío.");}

        this.rut = rut.trim().toUpperCase();
        this.servicioOfrecido = servicioOfrecido.trim();
    }

    public String getRut() {
        return rut;
    }

    public String getServicioOfrecido() {
        return servicioOfrecido;
    }

    @Override
    public String mostrarResumen() {
        return "Resumen del colaborador externo: " + this;
    }

    @Override
    public String toString() {
        return "Colaborador externo {" + super.toString()
                + ", RUT: " + rut
                + ", Servicio ofrecido: " + servicioOfrecido
                + "}";
    }
}