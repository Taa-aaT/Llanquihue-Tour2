package data;

import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;
import model.ServicioTuristico;

import java.util.ArrayList;
import java.util.List;

public class GestorServicios {


    public void mostrarServicios() {
        System.out.println("***** SERVICIOS TURÍSTICOS *****");
        for (ServicioTuristico servicio : coleccionServicios()) {
            servicio.mostrarInformacion();
        }
    }
    //SEMANA SEVEN 7
    public List<ServicioTuristico> coleccionServicios() {
        List<ServicioTuristico> servicios = new ArrayList<>();
        servicios.add(new RutaGastronomica("Tour del Vino",3.5,8));
        servicios.add(new RutaGastronomica("Ruta Gastronomica Puerto Montt", 4, 9));
        servicios.add(new PaseoLacustre("Ruta costanera", 2, "Catamarán"));
        servicios.add(new PaseoLacustre("Navegación por el Lago", 2.5, "Lancha"));
        servicios.add(new ExcursionCultural("Paseo por el Parque Nacional Vicente Pérez", 5, "Parque Nacional Vicente Pérez"));
        servicios.add(new ExcursionCultural("Recorrido Patrimonial", 6,"Teatro del Lago"));

        return servicios;
    }
}