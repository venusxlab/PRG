import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class Pelicula {

    private final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
    private static int contador = 0;

    private String titulo;
    private String codigo;
    private Genero genero;
    private LocalDate fechaRegistro;
    private LocalDate fechaBaja;
    private LocalDateTime fechaAlquiler;
    private boolean alquilada;


    public Pelicula(String titulo, String codigo, Genero genero, LocalDate fechaRegistro) {
        this.titulo = titulo;
        this.codigo = String.format("P-%04d",++contador);
        this.genero = genero;
        this.fechaRegistro = fechaRegistro;

        this.fechaAlquiler = null;
        this.alquilada = false;
        this.fechaBaja = null;

        //Ejemplo
        UUID.randomUUID().toString();
    }

    public String getTitulo() {
        return titulo;
    }

    public String getCodigo() {
        return codigo;
    }

    public Genero getGenero() {
        return genero;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public LocalDate getFechaBaja() {
        return fechaBaja;
    }

    public LocalDateTime getFechaAlquiler() {
        return fechaAlquiler;
    }

    public boolean isAlquilada() {
        return alquilada;
    }

    public void setFechaBaja(LocalDate fechaBaja) {
        this.fechaBaja = fechaBaja;
    }

    public void setFechaAlquiler(LocalDateTime fechaAlquiler) {
        this.fechaAlquiler = fechaAlquiler;
    }

    public void setAlquilada(boolean alquilada) {
        this.alquilada = alquilada;
    }

    public String mostrarInfoPelicula() {
        return this.toString();
    }

    @Override
    public String toString() {
        StringBuilder infoPelicula = new StringBuilder();
        infoPelicula.append("Titulo: " + this.titulo + "\n");
        infoPelicula.append("Codigo: " + this.codigo + "\n");
        infoPelicula.append("Genero: " + this.genero + "\n");
        infoPelicula.append("Fecha de registro: " + this.fechaRegistro.format(dtf) + "\n");
        infoPelicula.append("Alqilada: " + (this.alquilada ? "SI" : "NO" )+ "\n");
        infoPelicula.append("Fecha de alquiler: " + (this.fechaAlquiler==null ? "Sin fecha" : this.fechaAlquiler.format(dtf) ) + "\n");
        infoPelicula.append("Fecha de baja: " + (this.fechaBaja==null ? "Sin fecha" : this.fechaBaja.format(dtf) ) + "\n");
        return infoPelicula.toString();
    }
}
