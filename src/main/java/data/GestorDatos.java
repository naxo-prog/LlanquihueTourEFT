package data;

import model.Guia;
import model.Tour;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

// Clase encargada de leer los datos desde archivos.
public class GestorDatos {

    // Carga los tours desde el archivo tours.txt.
    public List<Tour> cargarTours() {

        List<Tour> tours = new ArrayList<>();

        InputStream input = getClass().getClassLoader().
                getResourceAsStream("tours.txt");

        if (input == null) {
            throw new IllegalArgumentException("No se encontró el archivo tours.txt");
        }

        BufferedReader br =
                new BufferedReader(new InputStreamReader(input));

        String linea;

        try {

            while ((linea = br.readLine()) != null) {

                String[] datos = linea.split(",");

                String nombre = datos[0];
                String destino = datos[1];
                int precio = Integer.parseInt(datos[2]);
                int duracion = Integer.parseInt(datos[3]);

                Guia guia = new Guia(
                        "Pedro",
                        "Gonzalez",
                        "11.111.111-1",
                        "912345678",
                        "pedro@gmail.com",
                        "Turismo de aventura");

                Tour tour = new Tour(
                        nombre,
                        destino,
                        precio,
                        duracion,
                        guia);

                tours.add(tour);

            }

            br.close();

            } catch (IOException e) {

            e.printStackTrace();

            }

        return tours;


    }

}
