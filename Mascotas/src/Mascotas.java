import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public abstract class Mascotas {

    protected String nombre;
    protected int edad;
    protected String estado;
    protected LocalDate fechaNacimiento;

    DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    //Se deja hecho el constructor para que nos ayude para luego
    public Mascotas(String nombre, String estado, LocalDate fechaNacimiento) {
        this.edad = LocalDate.now().getYear() - fechaNacimiento.getYear(); //El año de ahora meno el año en que nacio y da la edad.
        this.nombre = nombre;
        this.estado = estado;
        this.fechaNacimiento = fechaNacimiento;
    }

    //Lo hacemos aqui unicamente para ahorrar codigo, lo ponemos en protected para que puedan acceder sus hijos y el paquete
    protected String muestra(){
        StringBuilder s = new StringBuilder();
        s.append("Nombre: ").append(this.nombre).append("\n");
        s.append("Edad: ").append(this.edad).append("\n");
        s.append("Estado: ").append(this.estado).append("\n");
        s.append("Fecha nacimiento: ").append(this.fechaNacimiento.format(dtf)).append("\n");

        return s.toString();
    }

    //Como cada tipo de mascotas lo hace de manera diferente, se pone como abstracta.
    public abstract String hablar();

    public String cumpleannos(){
        String cumpleannos = "La mascota " + this.nombre + " celebra su cumpleaños " + this.fechaNacimiento;
        this.estado = "Feliz";
        return cumpleannos;
    }

    //Metodo para todos
    public String morir(){
        String morir = "La mascota " + this.nombre + " ha fallecido hoy " + LocalDate.now();
        this.estado = "Fallecido";
        return morir;
    }

    //hablar
}
