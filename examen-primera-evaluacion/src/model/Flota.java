package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Flota {

    private String nombre;
    private String codigoFlota;
    private LocalDate fechaCreacion;
    private Comandante almirante;
    private int maximoEscuadrones;
    private Escuadron[] escuadrones;
    private int contadorEscuadron = 0;
    private Piloto[] reserva;
    private int contadorReserva = 0;
    private int dimensionInicial = 10;

    private final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public Flota(String nombre, String codigoFlota, int maximoEscuadrones, Comandante almirante) {
        this.nombre = nombre;
        this.codigoFlota = codigoFlota;
        this.maximoEscuadrones = maximoEscuadrones;
        this.almirante = almirante;
        this.fechaCreacion = LocalDate.now();
        this.escuadrones = new Escuadron[maximoEscuadrones];
        this.reserva = new Piloto[this.dimensionInicial];
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getCodigoFlota() {
        return this.codigoFlota;
    }

    public LocalDate getFechaCreacion() {
        return this.fechaCreacion;
    }

    public Comandante getAlmirante() {
        return this.almirante;
    }

    public int getMaximoEscuadrones() {
        return this.maximoEscuadrones;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setAlmirante(Comandante almirante) {
        this.almirante = almirante;
    }

    //REGISTRAR ESCUADRON
    public boolean registrarEscuadron(Escuadron e){
        boolean resultado = false;



        return resultado;
    }

    //BUSCAR ESCUADRON POR CODIGO (DEVOLVER ESCUADRON Y CODIGO)
    public Escuadron buscarEscuadronPorCodigo(String codigoEscuadron){
        Escuadron escuadron = null;
        if (codigoEscuadron != null && !codigoEscuadron.isEmpty()){
            for (int i = 0; i < this.contadorEscuadron; i++) {
                if (this.escuadrones[i].getCodEscuadron().equals(codigoEscuadron)){
                    escuadron = this.escuadrones[i];
                    return escuadron;
                }
            }
        }
        return null;
    }

    //CALCULAR PERSONAL
    public int calcularPersonal(){
        int total = 0;
        for (int i = 0; i < this.contadorEscuadron; i++){
            total = total + this.escuadrones[i].getContadorPilotosAsignados() + 1;
            //CONSIGO LA SUMA DE TODOS LOS PILOTOS DE TODOS LOS ESCUADRONES DE LA FLOTA
            //A CADA UNO LES SUMO 1 YA QUE CADA ESCUADRON TIENE UN COMANDANTE
        }
        for (Piloto p : this.reserva){
            //POR CADA PILOTO EN EL ARRAY DE PILOTOS DE RESERVA LE SUMO 1 AL TOTAL
            total++;
        }
        //LE SUMO 1 AL TOTAL PARA INCLUIR AL ALMIRANTE DE LA FLOTA
        return total + 1;
    }

    //MOSTRAR ESTADISTICAS (EFICIENCIA MEDIA DE CADA ESCUADRON)
    public String mostrarEstadisticas(){
        final StringBuilder sb = new StringBuilder();
        for (int i = 0; i < this.contadorEscuadron; i++) {
            sb.append(i+1).append("- ").append(this.escuadrones[i].calcularEficienciaMedia()).append("\n");
        }
        return sb.toString();
    }

    //PROMOCIONAR PILOTO

    //MOVER A RESERVA

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append("Nombre: ").append(this.nombre).append("\n");
        sb.append("Codigo Flota: ").append(this.codigoFlota).append("\n");
        sb.append("Fecha Creacion: ").append(this.fechaCreacion.format(dtf)).append("\n");
        sb.append("Almirante: ").append(this.almirante).append("\n");
        sb.append("Maximo Escuadrones: ").append(this.maximoEscuadrones).append("\n");
        return sb.toString();
    }

    private void ampliarDimensionReserva(){
        //Se va sumando de 100 en 100. Dimension del array actual (100), los llena y le suma la dimension inicial (100).
        Piloto [] reservaAux = new Piloto[this.reserva.length + this.dimensionInicial];
        for (int i = 0; i < this.reserva.length; i++){
            reservaAux[i] = this.reserva[i];
        }
        //Hacemos que libros apunte a librosaux para que se borre solo y lo sobreescriba y se queda apuntando solo a ese.
        this.reserva = reservaAux;
    }
}
