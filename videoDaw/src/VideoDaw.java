import model.Cliente;
import model.Pelicula;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class VideoDaw {
    private String CIF;
    private String direccion;
    private LocalDate fechaAlta;
    private Pelicula[] peliculasRegistradas;
    private Cliente[] clientesRegistrados;
    private int nPeliculasRegistradas;
    private int nClientesRegistrados;

    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public VideoDaw(String CIF, String direccion) {
        this.CIF = CIF;
        this.direccion = direccion;
        this.fechaAlta = LocalDate.now();
        this.peliculasRegistradas = new Pelicula[100];
        this.clientesRegistrados = new Cliente[100];
        this.nClientesRegistrados = 0;
        this.nPeliculasRegistradas = 0;
    }

    public String getCIF() {
        return this.CIF;
    }

    public String getDireccion() {
        return this.direccion;
    }

    public LocalDate getFechaAlta() {
        return this.fechaAlta;
    }

    //REGISTRAR PELICULA
    public boolean registrarPelicula(Pelicula pelicula){
        boolean resultado = false;
        //Comprobación si es distinto de null para evitar excepción NullPointer, en caso contrario devuelve false
        if (pelicula != null) {
            if (this.nPeliculasRegistradas >= this.peliculasRegistradas.length){
                this.ampliarDimensionPelicula();
            }
            this.peliculasRegistradas[this.nPeliculasRegistradas] = pelicula;
            this.nPeliculasRegistradas++;
            resultado = true;
        }
        return resultado;
    }

    //DAR DE BAJA PELICULA
    public boolean darBajaPelicula(Pelicula pelicula) {
        boolean resultado = false;
        if (pelicula != null && pelicula.getFechaBaja() == null && !pelicula.getAlquilada()) {
            for (int i = 0; i < this.nPeliculasRegistradas; i++) {
                if (pelicula == this.peliculasRegistradas[i]) {
                    this.peliculasRegistradas[i].setFechaBaja(LocalDate.now());
                    resultado = true;
                }
            }
        }
        return resultado;
    }

    //DAR DE BAJA CLIENTE
    public boolean darBajaCliente(Cliente cliente){
        boolean resultado = false;
        if (cliente != null && cliente.getFechaBaja() == null) {
            for (int i = 0; i < this.nClientesRegistrados; i++) {
                if (this.clientesRegistrados[i] == cliente) {
                    this.clientesRegistrados[i].setFechaBaja(LocalDate.now());
                    resultado = true;
                }
            }
        }
        return resultado;
    }

    //MOSTRAR PELICULAS REGISTRADAS
    public String mostrarPeliculasRegistradas(){
        String infoPeliculas = "";
        //Se usa un for con el contador de películas registradas para no recorrer posiciones vacías (null)
        for (int i = 0; i < this.nPeliculasRegistradas; i++) {
            infoPeliculas += this.peliculasRegistradas[i].toString() + "\n";
        }
        return infoPeliculas;
    }

    //MOSTRAR CLIENTES REGISTRADOS
    public String mostrarClientesRegistrados(){
        String infoClientes = "";
        for (int i = 0; i < this.nClientesRegistrados; i++) {
            infoClientes += this.clientesRegistrados[i].toString() + "\n";
        }
        return infoClientes;
    }

    //ALQUILAR PELICULA
    public boolean alquilarPelicula(Pelicula pelicula, Cliente cliente){
        boolean resultado = false;
        if (pelicula != null && cliente != null && !pelicula.getAlquilada()
                && cliente.AlquilarPelicula(pelicula, cliente)) {
            pelicula.setFechaAlquiler(LocalDateTime.now());
            pelicula.setAlquilada(true);
            resultado = true;
        }
        return resultado;
    }

    //DEVOLVER PELICULA
    public boolean devolverPelicula(Pelicula pelicula, Cliente cliente) {
        boolean resultado = false;
        if (pelicula != null && cliente != null && pelicula.getAlquilada()
                && cliente.devolverPelicula(pelicula)) {
            pelicula.setFechaAlquiler(null);
            pelicula.setAlquilada(false);
            resultado = true;
        }
        return resultado;
    }

    //COMPROBAR SI SE HAN EXCEDIDO LAS 48 HORAS DE ALQUILER
    public boolean haExcedidoTiempoAlquiler(Pelicula pelicula) {
        boolean resultado = false;
        if (pelicula != null && pelicula.getAlquilada() && pelicula.getFechaAlquiler() != null) {
            LocalDateTime limite = pelicula.getFechaAlquiler().plusHours(48);
            resultado = limite.isBefore(LocalDateTime.now());
        }
        return resultado;
    }

    //REGISTRAR CLIENTE
    public boolean registrarCliente(Cliente cliente) {
        boolean resultado = false;
        if (cliente != null && this.buscarCliente(cliente.getDni()) == null) {
            if (this.nClientesRegistrados >= this.clientesRegistrados.length) {
                this.ampliarDimensionClientes();
            }
            this.clientesRegistrados[this.nClientesRegistrados] = cliente;
            this.nClientesRegistrados++;
            resultado = true;
        }
        return resultado;
    }

    //AMPLIAR DIMENSION ARRAY PELICULAS
    private void ampliarDimensionPelicula(){
        //Se va sumando de 100 en 100.
        Pelicula [] peliculasAux = new Pelicula[this.peliculasRegistradas.length + 100];
        for (int i = 0; i < this.peliculasRegistradas.length; i++){
            peliculasAux[i] = this.peliculasRegistradas[i];
        }
        this.peliculasRegistradas = peliculasAux;
    }

    //AMPLIAR DIMENSION ARRAY CLIENTES
    private void ampliarDimensionClientes(){
        Cliente [] clientesAux = new Cliente[this.clientesRegistrados.length + 100];
        for (int i = 0; i < this.clientesRegistrados.length; i++){
            clientesAux[i] = this.clientesRegistrados[i];
        }
        this.clientesRegistrados = clientesAux;
    }

    //BUSCAR CLIENTE EN CLIENTES REGISTRADOS POR DNI
    public Cliente buscarCliente(String dni) {
        for (int i = 0; i < this.nClientesRegistrados; i++) {
            Cliente c = this.clientesRegistrados[i];
            if (c.getFechaBaja() == null && c.getDni().equalsIgnoreCase(dni)) {
                return c;
            }
        }
        return null;
    }

    //BUSCAR PELICULA EN PELICULAS REGISTRADAS POR TITULO
    public Pelicula buscarPelicula(String titulo) {
        for (int i = 0; i < this.nPeliculasRegistradas; i++) {
            Pelicula p = this.peliculasRegistradas[i];
            if (p.getFechaBaja() == null && p.getTitulo().equalsIgnoreCase(titulo)) {
                return p;
            }
        }
        return null;
    }

    public String mostrarInfoVideoClub() {
        return this.toString();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("CIF: ").append(this.CIF).append("\n");
        sb.append("Dirección: ").append(this.direccion).append("\n");
        sb.append("Fecha Alta: ").append(this.fechaAlta == null ? "-" : this.fechaAlta.format(formatter)).append("\n");
        return sb.toString();
    }
}
