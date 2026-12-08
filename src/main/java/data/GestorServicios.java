package data;

import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;
import model.ServicioTuristico;

import java.util.ArrayList;
import java.util.List;

public class GestorServicios {

    public void mostrarServicios() {
        //RUTAS GASTRONOMICASSSS
        RutaGastronomica ruta1 = new RutaGastronomica("Tour del vino", 3.5, 8);
        RutaGastronomica ruta2 = new RutaGastronomica("Ruta Gastronomica Puerto Montt", 4, 9);

        //PASEITOS LACUSTRES
        PaseoLacustre paseo1 = new PaseoLacustre("Ruta costanera", 2, "Catamaran");
        PaseoLacustre paseo2 = new PaseoLacustre("Navegación por el Lago", 2.5, "Lancha");

        //EXCURSIONES CULTURALEzzZ
        ExcursionCultural excursion1 = new ExcursionCultural("Paseo por el Parque Nacional Vicente Perez", 2, "Parque Nacional Vicente Perez");
        ExcursionCultural excursion2 = new ExcursionCultural("Recorrido Patrimonial", 6, "Teatro del Lago");

        System.out.println("***** SERVICIOS TURÍSTICOS DE PRUEBA D: *****");
        System.out.println(ruta1);
        System.out.println(ruta2);
        System.out.println(paseo1);
        System.out.println(paseo2);
        System.out.println(excursion1);
        System.out.println(excursion2);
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