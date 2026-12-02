import model.Cliente;
import model.Pelicula;
import model.Tipo;

import java.util.Scanner;
void main() {
    Scanner scan = new Scanner(System.in);
    IO.println("Bienvenido a nuestro programa, porfavor, elija una opcion: ");
    final String dniPattern = "[0-9]{7,8}[A-Za-z]";
    final String cifPattern = "^[ABCDEFGHJKLMNPQRSUVW]\\d{7}[0-9A-J]$";
    String opcion = "8";
    String[] opciones = {"1. Crear y Registrar Videoclub", "2. Registrar pelicula en videoclub", "3. Crear y Registrar Cliente en Videoclub", "4. Alquilar Pelicula",
            "5. Devolver Pelicula", "6. Dar de Baja Cliente", "7. Dar de Baja Pelicula", "8. Salir"};
    VideoDaw videoClub = new VideoDaw("", "");
    do {
        switch (opcion) {
            case "1" -> {
                //CREAR Y REGISTRAR VIDEOCLUB
                IO.println("Porfavor Indique el CIF: ");
                scan = new Scanner(System.in);
                String cifVideoClub = scan.nextLine();
                MiUtils.comprobarPatronRepetidamente(cifPattern, cifVideoClub);
                IO.println("Ahora introduzca la direccion del videoclub: ");
                String direccion = scan.nextLine();
                videoClub = new VideoDaw(cifVideoClub, direccion);

            }

            case "2" -> {
                //REGISTRAR PELICULA EN VIDECLUB
                IO.println("Introduzca el titulo de la pelicula: ");
                String tituloPelicula = scan.nextLine();
                IO.println("Ahora introduzca el genero: (ACCION, AVENTURA, COMEDIA, DRAMA, TERROR, SUSPENSE, ROMANCE, FANTASIA, MUSICAL, DOCUMENTAL, FICCION)");
                String generoPelicula = scan.nextLine();
                Tipo genero = Tipo.valueOf(generoPelicula);
                Pelicula nuevaPelicula = new Pelicula(tituloPelicula, genero);
                if (videoClub.registrarPelicula(nuevaPelicula)) {
                    IO.println("Se ha registrado la pelicula correctamente.");
                }
            }

            case "3" -> {
                //CREAR Y REGISTRAR CLIENTE EN VIDEOCLUB
                IO.println("Introduzca su DNI: ");
                String dniCliente = scan.nextLine();
                MiUtils.comprobarPatronRepetidamente(dniPattern, dniCliente);
                IO.println("Introduzca su Nombre: ");
                String nombreCliente = scan.nextLine();
                IO.println("Introduzca su Direccion: ");
                String direccionCliente = scan.nextLine();
                IO.println("Introduzca su Fecha de nacimiento: (dd/mm/aaaa)");
                LocalDate fechaNacimientoCliente = LocalDate.parse(scan.nextLine());
                Cliente nuevoCliente = new Cliente(dniCliente, nombreCliente, direccionCliente, fechaNacimientoCliente);
                if (videoClub.registrarCliente(nuevoCliente)) {
                    IO.println("Se ha creado y registrado correctamente.");
                }
            }

            case "4" -> {
                //ALQUILAR PELICULA
                //PRIMERO PEDIR DATOS DE LA PELICULA QUE SE QUIERA ALQUILAR, Y DESPUES LOS DATOS DEL CLIENTE
                IO.println("Porfavor indique el titulo pelicula que quiere alquilar: ");
                String tituloAlquilar = scan.nextLine();


                //HAY MUCHAS PELICULAS Y MUCHOS CLIENTES POR LO QUE SE DEBE DE INDICAR CUAL DE TODOS ES
                //DESPUES LLAMAR A LA FUNCION ALQUILAR PELICULA DE LA CLASE VIDEODAW Y MOSTRAR MENSAJE EN CASO DE QUE SEA TRUE
            }

            case "5" -> {
                //DEVOLVER PELICULA
                //PRIMERO PEDIR DATOS DE LA PELICULA QUE SE QUIERA DEVOLVER Y DESPUES LOS DATOS DEL CLIENTE.
                //HAY MUCHAS PELICULAS Y MUCHOS CLIENTES POR LO QUE SE DEBE DE INDICAR CUAL DE TODOS ES
                //DESPUES LLAMAR A LA FUNCION DEVOLVER PELICULA DE LA CLASE VIDEODAW Y MOSTRAR MENSAJE EN CAOS DE QUE SEA TRUE
                //COMPROBAR QUE NO HAYAN PASADO LAS 48 HORAS DESDE QUE SE ALQUILÓ. EN CASO DE QUE SI, MENSAJE WARNING.
            }

            case "6" -> {
                //DAR DE BAJA A UN CLIENTE
                //PEDIR LOS DATOS DEL CLIENTE Y COMPROBAR QUE EXISTE SI NO LO HACE LA PROPIA CLASE
                //LLAMAR A LA FUNCION DAR DE BAJA A UN CLIENTE EN VIDEODAW
                //MOSTRAR MENSAJE EN CASO DE QUE HAYA SALIDO TRUE
            }

            case "7" -> {
                //DAR DE BAJA UNA PELICULA
                //PEDIR LOS DATOS DE LA PELICULA Y COMPROBAR QUE EXISTE SI NO LO HACE LA PROPIA CLASE
                //LLAMAR A LA FUNCION DAR DE BAJA A UNA PELICULA EN VIDEODAW
                //MOSTRAR MENSAJE EN CASO DE QUE HAYA SALIDO TRUE
            }

            case "8" -> {
                IO.println("Gracias por usar nuestros servicios, el programa se cerrará a continuación.");
            }

            default -> {
                IO.println("Porfavor, introduzca una opcion valida.");
            }

        }

    }while (!opcion.equals("8")) ;
}
