package util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Validador {

    public static int leerEntero(Scanner sc, String mensaje){
        sc = new Scanner(System.in);
        IO.println(mensaje);
        return sc.nextInt();
    }

    public static double leerDecimal(Scanner sc, String mensaje){
        sc = new Scanner(System.in);
        IO.println(mensaje);
        return sc.nextDouble();
    }


    public static boolean ValidarIban(String iban){
        Pattern patronIban = Pattern.compile("^[A-Za-z]{2}\\d{22}$"); //dos letras y 22 numeros
        Matcher mat = patronIban.matcher(iban); //Devuelve verdadero o falso si el string cumple el patron compilado
        return mat.matches();
    }

}
