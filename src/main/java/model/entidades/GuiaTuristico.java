package model.entidades;

import model.Registrable;

public class GuiaTuristico extends Persona implements Registrable {

    private final String especialidad;

    public GuiaTuristico(String nombre, String rut, Direccion direccion,String especialidad){
        super(nombre,rut,direccion);
        if (especialidad == null|| especialidad.isBlank()){
            throw new IllegalArgumentException("La especialidad no debe estar vacia");
        }
        this.especialidad = especialidad.trim();
    }

    public String getEspecialidad() {
        return especialidad;
    }

    @Override
    public String toString() {
        return "Guia Turístico [" + super.toString() + ", Especialidad = '" + especialidad + '\'' +
                ']';
    }
    public String mostrarResumen() {
        return "Datos del Guia Turistico: " + this;
    }
}
