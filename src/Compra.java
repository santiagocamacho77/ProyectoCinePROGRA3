public class Compra {
    private Pelicula pelicula;
    private Cliente cliente;
    private int cantidad;
    private double total;

    public Compra(Pelicula pelicula, Cliente cliente, int cantidad) {
        this.pelicula = pelicula;
        this.cliente = cliente;
        this.cantidad = cantidad;
        this.total = cantidad * pelicula.getPrecio();
    }

    public Pelicula getPelicula() {
        return pelicula;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getTotal() {
        return total;
    }


    public String formatear() {
        return String.format(
                "Película: %s | Cantidad: %d | Cliente: %s | Total: $%.2f",
                pelicula.getNombre(), cantidad, cliente.getNombreCompleto(), total
        );
    }
}
