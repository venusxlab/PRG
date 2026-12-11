package model;

import java.time.LocalDate;

public class Escuadron {

    private String nombreEscuadron;
    private final String codEscuadron;
    private int contador2 = 0;
    private LocalDate fechaCreacion;
    private Comandante comandante;
    private final int maxPilotos;
    private int contadorPilotosAsignados = 0;
    private Piloto [] pilotos;
    private final int EDAD_MINIMA = 18;

    public Escuadron(String nombreEscuadron, Comandante comandante, int maxPilotos) {
        this.nombreEscuadron = nombreEscuadron;
        this.codEscuadron = String.format("ESC-%05d", ++this.contador2);
        this.comandante = comandante;
        this.maxPilotos = maxPilotos;
        this.fechaCreacion = LocalDate.now();
        this.pilotos = new Piloto[maxPilotos];
    }

    public String getNombreEscuadron() {
        return this.nombreEscuadron;
    }

    public String getCodEscuadron() {
        return this.codEscuadron;
    }

    public LocalDate getFechaCreacion() {
        return this.fechaCreacion;
    }

    public Comandante getComandante() {
        return this.comandante;
    }

    public int getMaxPilotos() {
        return this.maxPilotos;
    }

    public int getContadorPilotosAsignados() {
        return this.contadorPilotosAsignados;
    }

    public void setNombreEscuadron(String nombreEscuadron) {
        this.nombreEscuadron = nombreEscuadron;
    }

    public void setComandante(Comandante comandante) {
        this.comandante = comandante;
    }

    //ASIGNAR PILOTO
    public boolean asignarPiloto(Piloto p){
        boolean resultado = false;
        if (p != null){
            for (int i = 0; i < this.maxPilotos; i++) {
                if (this.pilotos[i].getIndicativo().equalsIgnoreCase(p.getIndicativo())) {
                    if (this.pilotos[i].getDEI().equalsIgnoreCase(p.getDEI())){
                        break;
                    }
                }
            }
            if (this.pilotos.length <= this.maxPilotos){
                int edadPiloto = p.calcularEdad();
                if (edadPiloto >= this.EDAD_MINIMA){
                    p.setnIdentificacion(this.codEscuadron + "-" + p.getIdPiloto());
                    this.pilotos[this.contadorPilotosAsignados] = p;
                    this.contadorPilotosAsignados++;
                    resultado = true;
                }
            }
        }
        return resultado;
    }

    //ELIMINAR PILOTO
    public boolean eliminarPiloto(String DEI){
        boolean resultado = false;
        int index = -1;
        if (DEI != null){
            for (int i = 0; i < this.contadorPilotosAsignados; i++) {
                if (this.pilotos[i] != null){
                    if (this.pilotos[i].getDEI().equalsIgnoreCase(DEI)){
                        index = i;
                        break;
                    }
                }
            }
            if (index != -1){
                this.pilotos[index].setnIdentificacion(null);
                this.pilotos[index] = null;
                resultado = true;
                this.pilotos[index] = this.pilotos[this.contadorPilotosAsignados-1];
                this.pilotos[this.contadorPilotosAsignados-1] = null;
                this.contadorPilotosAsignados--;
            }
        }

        return resultado;
    }


    //MOSTRAR INFORMACION PILOTOS
    public String mostrarInformacionPilotos(){
        final StringBuilder sb = new StringBuilder();
        for (int i = 0; i < this.contadorPilotosAsignados; i++) {
            sb.append(this.pilotos[i]).append("\n");
        }
        return sb.toString();
    }

    //BUSCAR PILOTO POR DEI
    public boolean buscarPilotoPorDEI(String DEI){
        boolean resultado = false;
        for (int i = 0; i < this.maxPilotos; i++) {
            if (this.pilotos[i].getDEI().equalsIgnoreCase(DEI)){
                resultado = true;
            }
        }

        return resultado;
    }


    //CALCULAR EFICIENCIA MEDIA
    public double calcularEficienciaMedia(){
        double suma = 0;
        for (int i = 0; i < this.contadorPilotosAsignados; i++) {
            suma += this.pilotos[i].calcularEficiencia();
        }
        return suma / this.contadorPilotosAsignados;
    }


    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append("Nombre Escuadron: ").append(this.nombreEscuadron).append("\n");
        sb.append("Codigo Escuadron: ").append(this.codEscuadron).append("\n");
        sb.append("Fecha Creacion: ").append(this.fechaCreacion).append("\n");
        sb.append("Comandante: ").append(this.comandante).append("\n");
        sb.append("Maximo Pilotos: ").append(this.maxPilotos).append("\n");
        return sb.toString();
    }
}
