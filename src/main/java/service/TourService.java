package service;

import model.Tour;

import java.util.ArrayList;
import java.util.List;

// Clase encargada de administrar los tours.
public class TourService {

    private List<Tour> tours;

    public TourService() {
        tours = new ArrayList<>();
    }

    // Agrega un tour a la colección.
    public void agregarTour(Tour tour) {
        tours.add(tour);
    }

    // Muestra todos los tours registrados.
    public void mostrarTours() {

        for (Tour tour : tours) {
            System.out.println(tour);
        }
    }

    public Tour buscarTour(String nombre) {

        for (Tour tour : tours) {

            if (tour.getNombre().equalsIgnoreCase(nombre)) {
                return tour;
            }

        }

        return null;
    }

    // Muestra los tours cuyo precio es mayor o igual al indicado.
    public void filtrarPorPrecio(int precioMinimo) {

        for (Tour tour : tours) {

            if (tour.getPrecio() >= precioMinimo) {
                System.out.println(tour);
            }

        }

    }
}
