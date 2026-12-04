package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Cliente {
    private final String dni;
    private final String nombre;
    private  static int contador = 0;
    private final String numSocio;
    private String direccion;
    private final LocalDate fechaNacimiento;
    private LocalDate fechaBaja;
    private Pelicula [] peliculasAlquiladas;
    private int nPeliculasAlquiladas;

    private final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public Cliente(String dni, String nombre, String direccion, LocalDate fechaNacimiento) {
        this.dni = dni;
        this.nombre = nombre;
        this.direccion = direccion;
        this.fechaNacimiento = fechaNacimiento;
        this.numSocio = String.format("S-%04d", ++contador);
        this.fechaBaja = null;
        this.nPeliculasAlquiladas = 0;
        this.peliculasAlquiladas = new Pelicula[100];
    }

    public String getDni() {
        return this.dni;
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getNumSocio() {
        return this.numSocio;
    }

    public String getDireccion() {
        return this.direccion;
    }

    public LocalDate getFechaNacimiento() {
        return this.fechaNacimiento;
    }

    public LocalDate getFechaBaja() {
        return this.fechaBaja;
    }

    public Pelicula[] getPeliculasAlquiladas() {
        return this.peliculasAlquiladas;
    }

    public String mostrarPeliculasAlquiladas() {
        String historialPeliculas = "";
        for (int i = 0; i < this.peliculasAlquiladas.length; i++) {
            if (this.peliculasAlquiladas[i] != null){
                historialPeliculas = historialPeliculas + this.peliculasAlquiladas[i].toString();
            }
        }
        return historialPeliculas;
    }


    //ALQUILAR PELICULA
    public boolean AlquilarPelicula(Pelicula pelicula, Cliente cliente) {
        boolean resultado = false;
        if (pelicula != null && cliente != null){
            if (pelicula.getFechaBaja() == null && cliente.getFechaBaja() == null){
                if (this.nPeliculasAlquiladas >= this.peliculasAlquiladas.length){
                    cliente.amplDimenPeliculasAlquiladas();
                }
                this.peliculasAlquiladas[this.nPeliculasAlquiladas] = pelicula;
                this.nPeliculasAlquiladas++;
                resultado = true;
            }
        }
        return resultado;
    }

    //COMPROBAR MAYORIA DE EDAD (18 AÑOS)
    public static boolean esMayorDeEdad(LocalDate fechaNacimiento) {
        boolean resultado = false;
        if (fechaNacimiento != null) {
            LocalDate fechaMayoriaEdad = fechaNacimiento.plusYears(18);
            resultado = !fechaMayoriaEdad.isAfter(LocalDate.now());
        }
        return resultado;
    }

    public boolean devolverPelicula(Pelicula pelicula) {
        boolean resultado = false;
        for (int i = 0; i < this.nPeliculasAlquiladas; i++) {
            if (this.peliculasAlquiladas[i] == pelicula) {
                // desplazamos a la izquierda para no dejar huecos
                for (int j = i; j < this.nPeliculasAlquiladas - 1; j++) {
                    this.peliculasAlquiladas[j] = this.peliculasAlquiladas[j + 1];
                }
                this.peliculasAlquiladas[this.nPeliculasAlquiladas - 1] = null;
                this.nPeliculasAlquiladas--;
                resultado = true;
            }
        }
        return resultado;
    }

    private void amplDimenPeliculasAlquiladas(){
        //Se va sumando de 100 en 100. Dimension del array actual (100), los llena y le suma la dimension inicial (100).
        Pelicula [] peliculasAlquiladasAux = new Pelicula[this.peliculasAlquiladas.length + 100];
        for (int i = 0; i < this.peliculasAlquiladas.length; i++){
            peliculasAlquiladasAux[i] = this.peliculasAlquiladas[i];
        }
        //Hacemos que Movimientos apunte a MovimientosAux para que se borre solo y lo sobreescriba y se queda apuntando solo a ese.
        this.peliculasAlquiladas = peliculasAlquiladasAux;
    }


    public void setFechaBaja(LocalDate fechaBaja) {
        this.fechaBaja = fechaBaja;
    }

    public String mostrarInfoCliente() {
        return this.toString();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("DNI: ").append(this.dni).append("\n");
        sb.append("Nombre: ").append(this.nombre).append("\n");
        sb.append("Numero de socio: ").append(this.numSocio).append("\n");
        sb.append("Dirección: ").append(this.direccion).append("\n");
        sb.append("Fecha Nacimiento: ").append(this.fechaNacimiento.format(this.dtf)).append("\n");
        //sb.append("Fecha Baja: ").append(this.fechaBaja.format(this.dtf)).append("\n");
        sb.append("Fecha Baja: ").append(this.fechaBaja == null ? "-" : this.fechaBaja.format(dtf)).append("\n");
        return sb.toString();
    }
}

