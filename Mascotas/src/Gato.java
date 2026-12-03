import java.time.LocalDate;

public class Gato extends Mascotas{

    private String color;
    private boolean peloLargo;

    public Gato(String nombre, String estado, LocalDate fechaNacimiento,
                String color, boolean peloLargo) {
        super(nombre, estado, fechaNacimiento);
        this.color = color;
        this.peloLargo = peloLargo;
    }

    public String getColor() {
        return this.color;
    }

    public boolean isPeloLargo() {
        return this.peloLargo;
    }

    @Override
    public String hablar() {
        return "miaw, miaw";
    }

    @Override
    protected String muestra() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.muestra());
        sb.append("Color: ").append(this.color).append("\n");
        sb.append("Pelo largo: ");
        String s = this.peloLargo ? "SI" : "NO"; //Operador ternario sirve para hacer condiciones rapidas y simples con dos valores
        sb.append(s).append("\n");
        return sb.toString();
    }
}
