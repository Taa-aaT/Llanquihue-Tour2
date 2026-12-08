package ui;

import data.GestorServicios;
import data.GestorTours;
import data.GestorTrabajadores;
import model.ServicioTuristico;
import model.Tour;
import model.Trabajadores;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        //CORREPONDIENTE A EVALUACION SEMANA 6, NO IMPLEMENTADO AL MENU!!

        /*GestorServicios gestorServicios = new GestorServicios();
        gestorServicios.mostrarServicios();
        */


        //SEMANA 7 TAMPOCO ESTÁ EN LE MENU
        GestorServicios gestorServicios = new GestorServicios();
        List<ServicioTuristico> servicios = gestorServicios.coleccionServicios();

        System.out.println("***** SERVICIOS TURÍSTICOS *****");

        for (ServicioTuristico servicio : servicios) {
            servicio.mostrarInformacion();
        }



        //SEMANA 5
        Path rutaArchivo = Path.of("src/main/resources/tours.txt");
        Path rutaTrabajadores = Path.of("src/main/resources/trabajadores.txt");

        GestorTours gestorTours = new GestorTours();
        GestorTrabajadores gestorTrabajadores = new GestorTrabajadores();

        try {
            ArrayList<Tour> tours = gestorTours.cargarTours(rutaArchivo);
            ArrayList<Trabajadores> trabajadores =
                    gestorTrabajadores.cargarTrabajadores(rutaTrabajadores);

            Scanner teclado = new Scanner(System.in);

            Menu menu = new Menu(
                    tours,
                    trabajadores,
                    teclado,
                    gestorTours,
                    rutaArchivo,
                    gestorTrabajadores,
                    rutaTrabajadores
            );
            menu.mostrarMenuPrincipal();

        } catch (IOException e) {
            System.out.println("No se pudo leer un archivo: " + e.getMessage());
        }


    }
}