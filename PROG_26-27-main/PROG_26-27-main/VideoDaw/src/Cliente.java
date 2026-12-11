import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Cliente {

    private String nombre;
    private String dni;
    private String numSocio;
    private String direccion;
    private LocalDate fechaNacimiento;
    private LocalDate fechaBaja;
    private Pelicula [] peliculasAlquiladas;

    private final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
    private static int contadorSocios = 0;
    private int numPeliculas;

    public Cliente(String nombre, String dni, String direccion, LocalDate fechaNacimiento) {
        this.nombre = nombre;
        this.dni = dni;
        this.direccion = direccion;
        this.fechaNacimiento = fechaNacimiento;

        this.numSocio = String.format("S-%4d", ++contadorSocios);
        this.fechaBaja = null;
        this.peliculasAlquiladas = new Pelicula[10];
    }

    public String getNombre() {
        return nombre;
    }

    public String getDni() {
        return dni;
    }

    public String getNumSocio() {
        return numSocio;
    }

    public String getDireccion() {
        return direccion;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public LocalDate getFechaBaja() {
        return fechaBaja;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setFechaBaja(LocalDate fechaBaja) {
        this.fechaBaja = fechaBaja;
    }

    public boolean tienePeliculasAlquiladas() {
        boolean tienePeliculasAlquiladas = false;
        if(this.numPeliculas > 0){
            for(int i = 0; i < this.numPeliculas; i++){
                if(this.peliculasAlquiladas[i].isAlquilada()){
                    tienePeliculasAlquiladas = true;
                    return tienePeliculasAlquiladas;
                }
            }
        }
        return tienePeliculasAlquiladas;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append("Nombre= ").append(this.nombre).append("\n");
        sb.append("Dni= ").append(this.dni).append("\n");
        sb.append("NumSocio= ").append(this.numSocio).append("\n");
        sb.append("Direccion= ").append(this.direccion).append("\n");
        sb.append("FechaNacimiento= ").append(this.fechaNacimiento).append("\n");
        sb.append("FechaBaja= ").append(this.fechaBaja==null ? "Sin fecha" : this.fechaBaja.format(dtf)).append("\n");
        return sb.toString();
    }

    public String mostrarInfoCliente() {
        return this.toString();
    }

    public String mostrarPeliculasAlquiladas() {
        StringBuilder sb = new StringBuilder();
        if(this.numPeliculas > 0){
            for(int i = 0; i < this.numPeliculas; i++){
                sb.append(this.peliculasAlquiladas[i].toString());
            }
        }else{
            sb.append("NO HAY PELICULAS ALQUILADAS");
        }
        return sb.toString();
    }

    public void alquilarPelicula(Pelicula pelicula) {
        //Necesito comprobar el limite del array y en tal caso aumentar la dimension
        if(this.numPeliculas == this.peliculasAlquiladas.length){
            this.aumentarPeliculas();
        }
        this.peliculasAlquiladas[this.numPeliculas] = pelicula;
        this.numPeliculas++;
    }

    private void aumentarPeliculas(){
        Pelicula [] pelisAux = new Pelicula[this.peliculasAlquiladas.length * 2];
        for(int i = 0; i < this.numPeliculas; i++){
            pelisAux[i] = this.peliculasAlquiladas[i];
        }
        this.peliculasAlquiladas = pelisAux;
    }
}
