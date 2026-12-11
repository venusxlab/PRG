package model;

import java.time.LocalDate;

public abstract class Humanoide {

    protected String nombre;
    protected LocalDate fechaNacimiento;
    protected String DEI; //8 digitos y una letra mayuscula
    protected String planetaOrigen;
    protected String nIdentificacion;

    public Humanoide(String nombre, LocalDate fechaNacimiento, String DEI, String planetaOrigen) {
        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
        this.DEI = DEI;
        this.planetaOrigen = planetaOrigen;
    }

    public Humanoide() {

    }

    public String getNombre() {
        return this.nombre;
    }

    public LocalDate getFechaNacimiento() {
        return this.fechaNacimiento;
    }

    public String getDEI() {
        return this.DEI;
    }

    public String getPlanetaOrigen() {
        return this.planetaOrigen;
    }

    public String getnIdentificacion() {
        return this.nIdentificacion;
    }

    public void setnIdentificacion(String nIdentificacion) {
        this.nIdentificacion = nIdentificacion;
    }

    protected int calcularEdad(){
        int edad;

        LocalDate fechaActual = LocalDate.now();
        int anioActual = fechaActual.getYear();
        int anioNacimiento = this.fechaNacimiento.getYear();
        edad = anioActual - anioNacimiento;

        return edad;
    }
}
