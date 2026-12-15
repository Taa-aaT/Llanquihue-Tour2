package data;

import model.Registrable;
import model.entidades.Cliente;
import model.entidades.ColaboradorExterno;
import model.entidades.Direccion;
import model.entidades.GuiaTuristico;
import model.entidades.Vehiculo;

import java.util.ArrayList;

public class GestorEntidades {

    private final ArrayList<Registrable> entidades = new ArrayList<>();

    public GestorEntidades() {
        cargarDatos();
    }

    private void cargarDatos() {
        entidades.add(new Cliente("Camila Soto", "11111111-1",
                new Direccion("Los Laureles", "120", "Llanquihue"),
                "+56911111111"));

        entidades.add(new GuiaTuristico("Diego Pérez", "22222222-2",
                new Direccion("Los Alerces", "45", "Frutillar"),
                "Recorridos lacustres"));

        entidades.add(new Vehiculo("Van turística", "Transporte", "ABCD-12", 12));

        entidades.add(new ColaboradorExterno("Marketing Patagonia", "Marketing", "33333333-3", "Difusión de servicios turísticos"));
    }

    public void agregarEntidad(Registrable entidad) {
        if (entidad == null) {
            throw new IllegalArgumentException("La entidad no puede ser nula.");
        }

        entidades.add(entidad);
    }

    public ArrayList<Registrable> obtenerEntidades() {
        return new ArrayList<>(entidades);
    }

    public String generarResumenes() {
        StringBuilder resumen = new StringBuilder();

        for (Registrable entidad : entidades) {
            if (entidad instanceof Cliente) {
                resumen.append("Tipo de entidad: Cliente\n");
            } else if (entidad instanceof GuiaTuristico) {
                resumen.append("Tipo de entidad: Guía turístico\n");
            } else if (entidad instanceof Vehiculo) {
                resumen.append("Tipo de entidad: Vehículo\n");
            } else if (entidad instanceof ColaboradorExterno) {
                resumen.append("Tipo de entidad: Colaborador externo\n");
            }

            resumen.append(entidad.mostrarResumen()).append("\n\n");
        }

        if (resumen.length() == 0) {
            return "No hay entidades registradas.";
        }

        return resumen.toString();
    }
}