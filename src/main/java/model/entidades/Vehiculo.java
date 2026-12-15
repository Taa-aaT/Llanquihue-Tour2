package model.entidades;

import model.Registrable;

public class Vehiculo extends RecursoAgencia implements Registrable {

    private final String patente;
    private final int capacidad;

    public Vehiculo(String nombre, String tipoRecurso, String patente, int capacidad) {
        super(nombre, tipoRecurso);

        if (patente == null || patente.isBlank()) {
            throw new IllegalArgumentException("La patente no puede estar vacía.");}

        if (capacidad <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser mayor que cero.");}

        this.patente = patente.trim();
        this.capacidad = capacidad;
    }

    public String getPatente() {
        return patente;}

    public int getCapacidad() {
        return capacidad;}

    @Override
    public String mostrarResumen() {
       return "Resumen del vehículo: " + this;
    }

    @Override
    public String toString() {
        return "Vehículo {" + super.toString()
                + ", Patente: " + patente
                + ", Capacidad: " + capacidad
                + "}";
    }
}