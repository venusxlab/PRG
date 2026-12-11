package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Piloto extends Humanoide implements Calificable{

    private TipoNave tipoNave;
    private Rango rango;
    private int contador = 0;
    private int idPiloto;
    private String indicativo;
    private LocalDate fechaAlta;
    private int HorasVuelo;
    private double punteria;
    private double Maniobra;

    private final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public Piloto(String nombre, LocalDate fechaNacimiento, String DEI, String planetaOrigen,
                  TipoNave tipoNave, Rango rango, String indicativo) {
        super(nombre, fechaNacimiento, DEI, planetaOrigen);
        this.tipoNave = tipoNave;
        this.rango = rango;
        this.idPiloto = ++contador;
        this.indicativo = indicativo;
        this.fechaAlta = LocalDate.now();
        this.HorasVuelo = 0;
        this.punteria = 0;
        this.Maniobra = 0;

    }

    public TipoNave getTipoNave() {
        return this.tipoNave;
    }

    public Rango getRango() {
        return this.rango;
    }

    public int getIdPiloto() {
        return this.idPiloto;
    }

    public LocalDate getFechaAlta() {
        return this.fechaAlta;
    }

    public int getHorasVuelo() {
        return this.HorasVuelo;
    }

    public double getPunteria() {
        return this.punteria;
    }

    public double getManiobra() {
        return this.Maniobra;
    }

    public String getIndicativo() {
        return this.indicativo;
    }

    public void setTipoNave(TipoNave tipoNave) {
        this.tipoNave = tipoNave;
    }

    public void setRango(Rango rango) {
        this.rango = rango;
    }

    public void setHorasVuelo(int horasVuelo) {
        HorasVuelo = horasVuelo;
    }

    public void setManiobra(double maniobra) {
        Maniobra = maniobra;
    }

    public void setPunteria(double punteria) {
        this.punteria = punteria;
    }


    @Override
    public double calcularEficiencia() {
        return (this.punteria + this.Maniobra) / 2 + Math.min(this.HorasVuelo / 100.0, 10);
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append("Tipo Nave: ").append(this.tipoNave).append("\n");
        sb.append("Rango: ").append(this.rango).append("\n");
        sb.append("id Piloto: ").append(this.idPiloto).append("\n");
        sb.append("Indicativo: ").append(this.indicativo).append("\n");
        sb.append("Fecha Alta: ").append(this.fechaAlta.format(dtf)).append("\n");
        sb.append("Horas Vuelo: ").append(this.HorasVuelo).append("\n");
        sb.append("Punteria: ").append(this.punteria).append("\n");
        sb.append("Maniobra: ").append(this.Maniobra).append("\n");
        return sb.toString();
    }
}
