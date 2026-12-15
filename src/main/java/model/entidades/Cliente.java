package model.entidades;
import model.Registrable;

public class Cliente extends Persona implements Registrable {

    private final String telefono;

    public Cliente(String nombre, String rut, Direccion direccion,String telefono) {
        super(nombre,rut,direccion);
        if (telefono == null || telefono.isBlank()){
            throw new IllegalArgumentException("El numero de telefono no puede estar vacio");
        }
        this.telefono=telefono.trim();
    }

    public String getTelefono() {
        return telefono;
    }

    @Override
    public String mostrarResumen() {
        return "Datos del Cliente: " + this;
    }

    @Override
    public String toString() {
        return "Cliente [" + super.toString() +", Telefono = '" + telefono + '\'' +
                ']';
    }
}
