import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;

public class VideoDaw {

    private final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    private String cif;
    private String direccion;
    private LocalDate fechaAlta;

    private Pelicula [] peliculasRegistradas;
    private Cliente [] clientesRegistrados;

    private int contadorClientes = 0;
    private int contadorPeliculas = 0;

    public VideoDaw(String cif, String direccion, LocalDate fechaAlta) {
        this.cif = cif;
        this.direccion = direccion;
        this.fechaAlta = fechaAlta;

        peliculasRegistradas = new Pelicula[100];
        clientesRegistrados = new Cliente[100];
    }

    public String getCif() {
        return cif;
    }

    public String getDireccion() {
        return direccion;
    }

    public LocalDate getFechaAlta() {
        return fechaAlta;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public boolean registrarPelicula(Pelicula pelicula) {
        boolean registrado = false;
        if(pelicula != null){
            int index = this.buscarPeliculaCodigo(pelicula);

            if(index != -1){
                if(this.contadorPeliculas == this.peliculasRegistradas.length){
                    this.aumentarPeliculas();
                }
                peliculasRegistradas[this.contadorPeliculas] = pelicula;
                this.contadorPeliculas++;
            }
        }

        return registrado;
    }

    public int buscarPeliculaCodigo(Pelicula pelicula){
        int index = -1;
        if(pelicula != null) {
            for (int i = 0; i < this.contadorPeliculas; i++) {
                if (this.peliculasRegistradas[i].getCodigo().equalsIgnoreCase(pelicula.getCodigo())) {
                    index = i;
                    break;
                }
            }
        }
        return index;
    }

    public boolean registrarCliente(Cliente cliente) {
        boolean registrado = false;
        if(cliente != null) {
            int index = buscarClienteDni(cliente);
            if(index == -1) {
                //Comprobar tamaña del array o aumentar dimension
                if(this.contadorClientes == this.clientesRegistrados.length) {
                    this.aumentarClientes();
                }
                this.clientesRegistrados[this.contadorClientes] = cliente;
                this.contadorClientes++;
                registrado = true;
            }
        }
        return registrado;
    }

    private int buscarClienteDni(Cliente cliente) {
        int index = -1;
        if( this.contadorClientes > 0 ) {
            for (int i = 0; i < this.contadorClientes; i++) {
                if(this.clientesRegistrados[i].getDni().equalsIgnoreCase(cliente.getDni())) {
                    index = i;
                    break;
                }
            }
        }
        return index;
    }

    public boolean alquilarPelicula(Pelicula pelicula, Cliente cliente) {
        boolean alquilado = false;
        if(pelicula != null && cliente != null) {
            int index = this.buscarPeliculaCodigo(pelicula);
            int indexCliente = this.buscarClienteDni(cliente);
            if(index != -1 && indexCliente != -1) {
                if(!this.peliculasRegistradas[index].isAlquilada() &&
                        this.peliculasRegistradas[index].getFechaBaja() != null) {
                    this.peliculasRegistradas[index].setAlquilada(true);
                    this.peliculasRegistradas[index].setFechaAlquiler(LocalDateTime.now());
                    this.clientesRegistrados[indexCliente].alquilarPelicula(this.peliculasRegistradas[index]);
                    alquilado = true;
                }
            }
        }
        return alquilado;
    }

    public boolean bajaCliente(Cliente cliente) {
        boolean estado = false;
        if (cliente != null) {
            int index = this.buscarClienteDni(cliente);
            if(index != -1) {
                //Comprobar si tiene peliculas alquilas
                if(this.clientesRegistrados[index].tienePeliculasAlquiladas() == false) {
                    this.clientesRegistrados[index].setFechaBaja(LocalDate.now());
                    estado = true;
                }
            }
        }
        return estado;
    }

    public boolean devolverPelicula(Pelicula pelicula, Cliente cliente) {
        boolean alquilado = false;
        if(pelicula != null && cliente != null) {
            int index = this.buscarPeliculaCodigo(pelicula);
            int indexCliente = this.buscarClienteDni(cliente);
            if(index != -1 && indexCliente != -1) {
                if(this.peliculasRegistradas[index].isAlquilada() &&
                        this.peliculasRegistradas[index].getFechaBaja() != null) {
                    //Comprobacion de las 48H
                    long fechaAlquiler = this.peliculasRegistradas[index].getFechaAlquiler().
                            toEpochSecond((ZoneOffset) ZoneId.of("Europe/Madrid"));
                    long fechaActual = LocalDateTime.now().
                            toEpochSecond((ZoneOffset) ZoneId.of("Europe/Madrid"));

                    if(fechaActual - fechaAlquiler <= 172800) {
                        alquilado = true;
                        this.peliculasRegistradas[index].setAlquilada(false);
                        this.peliculasRegistradas[index].setFechaAlquiler(null);
                    }

                }
            }
        }
        return alquilado;

    }

    public boolean bajaPelicula(Pelicula pelicula) {
        boolean estado = false;
        if (pelicula != null) {
            int index = this.buscarPeliculaCodigo(pelicula);
            if(index != -1) {
                if(this.peliculasRegistradas[index].isAlquilada() == false) {
                    if(this.peliculasRegistradas[index].getFechaBaja() != null){
                        this.peliculasRegistradas[index].setFechaBaja(LocalDate.now());
                        estado = true;
                    }
                }
            }
        }
        return estado;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append("Cif= ").append(cif).append("\n");
        sb.append("Direccion= ").append(direccion).append("\n");
        sb.append("FechaAlta=").append(fechaAlta).append("\n");
        return sb.toString();
    }

    public String mostarInfoVideoclub(){
        return this.toString();
    }

    public String mostrarPeliculas(){
        StringBuilder sb = new StringBuilder();
        if(this.contadorPeliculas > 0 ){
            for(int i = 0; i < this.contadorPeliculas; i++){
                sb.append(this.peliculasRegistradas[i].toString());
            }
        }else{
            sb.append("NO HAY PELICULAS REGISTRADAS");
        }
        return sb.toString();
    }

    public String mostrarClientes(){
        StringBuilder sb = new StringBuilder();
        if(this.contadorClientes > 0 ){
            for(int i = 0; i < this.contadorClientes; i++){
                sb.append(this.clientesRegistrados[i].toString());
            }
        }else{
            sb.append("NO HAY CLIENTES REGISTRADOS");
        }
        return sb.toString();
    }

    private void aumentarPeliculas(){
        Pelicula [] pelisAux = new Pelicula[this.peliculasRegistradas.length * 2];
        for(int i = 0; i < this.contadorPeliculas; i++){
            pelisAux[i] = this.peliculasRegistradas[i];
        }
        this.peliculasRegistradas = pelisAux;
    }

    private void aumentarClientes(){
        Cliente [] clientesAux = new Cliente[this.clientesRegistrados.length * 2];
        for(int i = 0; i < this.contadorClientes; i++){
            clientesAux[i] = this.clientesRegistrados[i];
        }
        this.clientesRegistrados = clientesAux;
    }

}
