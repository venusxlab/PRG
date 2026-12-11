package model;

import java.time.LocalDate;

public class Comandante extends Piloto{

    private String codComandante;
    private double estrategia;
    private double liderazgo;
    private int contador1 = 0;


    public Comandante(String nombre, LocalDate fechaNacimiento, String DEI, String planetaOrigen, TipoNave tipoNave, Rango rango, String indicativo,
                      double estrategia, double liderazgo) {
        super(nombre, fechaNacimiento, DEI, planetaOrigen, tipoNave, rango, indicativo);
        this.codComandante = String.format("CMD-%04d", ++this.contador1);
        this.estrategia = estrategia;
        this.liderazgo = liderazgo;
    }

    public String getCodComandante() {
        return this.codComandante;
    }

    public double getEstrategia() {
        return this.estrategia;
    }

    public double getLiderazgo() {
        return this.liderazgo;
    }

    @Override
    public double calcularEficiencia() {
        return (super.calcularEficiencia()) + (estrategia + liderazgo) / 2;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("Codigo Comandante: ").append(this.codComandante).append("\n");
        sb.append("Estrategia: ").append(this.estrategia).append("\n");
        sb.append("Liderazgo: ").append(this.liderazgo).append("\n");
        return sb.toString();
    }
}
