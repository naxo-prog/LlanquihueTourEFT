package model;

public class Reserva {

    private int idReserva;
    private Cliente cliente;
    private Tour tour;
    private String fecha;
    private int cantidadPersonas;

    public Reserva(int idReserva, Cliente cliente,
                   Tour tour, String fecha, int cantidadPersonas) {

        this.idReserva = idReserva;
        this.cliente = cliente;
        this.tour = tour;
        this.fecha = fecha;
        this.cantidadPersonas = cantidadPersonas;
    }

    public int getIdReserva() {
        return idReserva;
    }

    public void setIdReserva(int idReserva) {
        this.idReserva = idReserva;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Tour getTour() {
        return tour;
    }

    public void setTour(Tour tour) {
        this.tour = tour;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public int getCantidadPersonas() {
        return cantidadPersonas;
    }

    public void setCantidadPersonas(int cantidadPersonas) {
        this.cantidadPersonas = cantidadPersonas;
    }

    @Override
    public String toString() {
        return "Reserva{" +
                "idReserva=" + idReserva +
                ", cliente=" + cliente +
                ", tour=" + tour +
                ", fecha='" + fecha + '\'' +
                ", cantidadPersonas=" + cantidadPersonas +
                '}';
    }
}
