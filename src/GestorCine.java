import java.util.*;

public class GestorCine {
    private final Map<String,Pelicula> catalogo = new LinkedHashMap<>();
    private final Map<String,Integer> vendidos = new HashMap<>();
    private final List<Compra> compras = new ArrayList<>();
    private double totalRecaudado = 0.0;


    public GestorCine() {

        registrarPelicula(new Pelicula("XMEN", 2.25,23));
        registrarPelicula(new Pelicula("MARIO",3.25,23));
        registrarPelicula(new Pelicula("BATMAN",3.75, 23));

    }

    private void registrarPelicula(Pelicula p) {
        catalogo.put(p.getNombre(),p);
        vendidos.put(p.getNombre(),0);
    }

    public List<String> getNombresPeliculas(){
        return new ArrayList<>(catalogo.keySet());
    }

    public Pelicula getPelicula(String nombre){
        return catalogo.get(nombre);
    }


    public Compra comprar (String nombrePelicula, Cliente cliente, int cantidad){

        if (cliente == null) throw new IllegalArgumentException("El cliente no puede ser nulo");
        if (nombrePelicula== null) throw new IllegalArgumentException("El nombre del pelicula no puede ser nulo");
        if (cantidad < 1 || cantidad > 4) throw new IllegalArgumentException("El cantidad debe ser entre 1 y 4 boletos");


        Pelicula peli= catalogo.get(nombrePelicula);
        int vendidosActuales= vendidos.get(nombrePelicula);
        int disponibles= peli.getCapacidad() - vendidosActuales;

        if(cantidad> disponibles) throw new IllegalArgumentException("No hay suficientes asientos disponibles" + disponibles);

        Compra compra = new Compra(peli,cliente,cantidad);
        compras.add(compra);
        vendidos.put(nombrePelicula,vendidosActuales + cantidad);
        totalRecaudado += compra.getTotal();
        return compra;

    }

    public int getVendidos(String nombrePelicula){
        return vendidos.getOrDefault(nombrePelicula,0);

    }


    public int getDisponibles(String nombrePelicula){
        Pelicula p = catalogo.get(nombrePelicula);
        return p.getCapacidad() - getVendidos(nombrePelicula);
    }

    public double getTotalRecaudado() {
        return totalRecaudado;
    }

}
