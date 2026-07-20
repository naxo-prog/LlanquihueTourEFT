package app;

import model.Cliente;
import model.Guia;
import model.Tour;
import service.TourService;
import data.GestorDatos;
import java.util.List;
import interfaces.Registrable;
import java.util.ArrayList;


public class Main {

    // Metodo principal que inicia la aplicación.
    public static void main (String[] arg) {

        // Creación de objetos principales del sistema.
        Cliente cliente = new Cliente(
                "Ignacio",
                "Navarrete",
                "12.345.678-9",
                "987654321",
                "ignacio@gmail.com",
                150);

        Guia guia = new Guia(
                "Pedro",
                "Gonzalez",
                "11.111.111-1",
                "912345678",
                "pedro@gmail.com",
                "Turismo de aventura");

        // Lista polimórfica para registrar diferentes tipos de objetos.
        List<Registrable> registros = new ArrayList<>();

        registros.add(cliente);
        registros.add(guia);

        for (Registrable registro : registros) {

            registro.registrar();

            if (registro instanceof Cliente) {
                System.out.println("Es un Cliente");
            }

            if (registro instanceof Guia) {
                System.out.println("Es un Guía");
            }

        }


        TourService servicio = new TourService();

        // Carga de los tours desde el archivo de texto.
        GestorDatos gestor = new GestorDatos();

        List<Tour> tours = gestor.cargarTours();

        for (Tour tour : tours) {
            servicio.agregarTour(tour);
        }

        System.out.println("======================================");
        System.out.println("       LISTADO DE TOURS");
        System.out.println("======================================");

        servicio.mostrarTours();

        System.out.println();
        System.out.println("======================================");
        System.out.println("   TOURS DESDE $40.000");
        System.out.println("======================================");

        servicio.filtrarPorPrecio(40000);

        System.out.println();
        System.out.println("======================================");
        System.out.println("       BÚSQUEDA DE TOUR");
        System.out.println("======================================");

        Tour tourBuscado = servicio.buscarTour("Volcán Osorno");

        if (tourBuscado != null) {
            System.out.println(tourBuscado);
        } else {
            System.out.println("Tour no encontrado.");
        }

        System.out.println();
        System.out.println("======================================");
        System.out.println("         INFORMACIÓN CLIENTE");
        System.out.println("======================================");

        System.out.println(cliente);

        System.out.println();
        System.out.println("======================================");
        System.out.println("          INFORMACIÓN GUÍA");
        System.out.println("======================================");

        System.out.println(guia);

    }

}
