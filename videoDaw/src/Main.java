import model.Cliente;
import model.Pelicula;
import model.Tipo;

import java.time.LocalDate;

void main() {
    final String dniPattern = "[0-9]{7,8}[A-Za-z]";
    final String cifPattern = "^[ABCDEFGHJKLMNPQRSUVW]\\d{7}[0-9A-J]$";
    final String generoPattern = "(?i)ACCION|AVENTURA|COMEDIA|DRAMA|TERROR|SUSPENSE|ROMANCE|FANTASIA|MUSICAL|DOCUMENTAL|FICCION";
    String opcion = "";
    String[] opciones = {"1. Crear y Registrar Videoclub", "2. Registrar pelicula en videoclub", "3. Crear y Registrar Cliente en Videoclub", "4. Alquilar Pelicula",
            "5. Devolver Pelicula", "6. Dar de Baja Cliente", "7. Dar de Baja Pelicula", "8. Salir"};
    VideoDaw videoClub = new VideoDaw("", "");

    IO.println("Bienvenido a nuestro programa.");
    do {
        opcion = MiUtils.generarMenuOpciones(opciones);
        switch (opcion) {
            case "1" -> {
                //CREAR Y REGISTRAR VIDEOCLUB
                String cifVideoClub = MiUtils.comprobarPatronRepetidamente(cifPattern, "Por favor indique el CIF: ");
                String direccion = MiUtils.leerTextoPantalla("Ahora introduzca la direccion del videoclub: ");
                videoClub = new VideoDaw(cifVideoClub, direccion);
                IO.println("Videoclub creado correctamente.");
            }

            case "2" -> {
                //REGISTRAR PELICULA EN VIDEOCLUB
                String tituloPelicula = MiUtils.leerTextoPantalla("Introduzca el titulo de la pelicula: ");
                String generoPelicula = MiUtils.comprobarPatronRepetidamente(generoPattern,
                        "Ahora introduzca el genero: (ACCION, AVENTURA, COMEDIA, DRAMA, TERROR, SUSPENSE, ROMANCE, FANTASIA, MUSICAL, DOCUMENTAL, FICCION)");
                Tipo genero = Tipo.valueOf(generoPelicula.toUpperCase());
                Pelicula nuevaPelicula = new Pelicula(tituloPelicula, genero);
                if (videoClub.registrarPelicula(nuevaPelicula)) {
                    IO.println("Se ha registrado la pelicula correctamente.");
                }
            }

            case "3" -> {
                //CREAR Y REGISTRAR CLIENTE EN VIDEOCLUB
                String dniCliente = MiUtils.comprobarPatronRepetidamente(dniPattern, "Introduzca su DNI: ");
                String nombreCliente = MiUtils.leerTextoPantalla("Introduzca su Nombre: ");
                String direccionCliente = MiUtils.leerTextoPantalla("Introduzca su Direccion: ");
                LocalDate fechaNacimientoCliente = MiUtils.leerFechaPantalla("Introduzca su Fecha de nacimiento: (dd/mm/aaaa)");
                if (!Cliente.esMayorDeEdad(fechaNacimientoCliente)) {
                    IO.println("El cliente debe ser mayor de edad para registrarse.");
                } else {
                    Cliente nuevoCliente = new Cliente(dniCliente, nombreCliente, direccionCliente, fechaNacimientoCliente);
                    if (videoClub.registrarCliente(nuevoCliente)) {
                        IO.println("Se ha creado y registrado correctamente.");
                    } else {
                        IO.println("Ya existe un cliente con ese DNI.");
                    }
                }
            }

            case "4" -> {
                //ALQUILAR PELICULA
                String tituloAlquilar = MiUtils.leerTextoPantalla("Por favor indique el titulo de la pelicula que quiere alquilar: ");
                Pelicula pelicula = videoClub.buscarPelicula(tituloAlquilar);
                if (pelicula == null) {
                    IO.println("No existe ninguna pelicula activa con ese titulo.");
                } else {
                    String dni = MiUtils.comprobarPatronRepetidamente(dniPattern, "Indique el DNI del cliente: ");
                    Cliente cliente = videoClub.buscarCliente(dni);
                    if (cliente == null) {
                        IO.println("No existe ningun cliente activo con ese DNI.");
                    } else if (videoClub.alquilarPelicula(pelicula, cliente)) {
                        IO.println("La pelicula se ha alquilado correctamente.");
                    } else {
                        IO.println("No se ha podido alquilar (puede que ya este alquilada).");
                    }
                }
            }

            case "5" -> {
                //DEVOLVER PELICULA
                String tituloDevolver = MiUtils.leerTextoPantalla("Indique el titulo de la pelicula que quiere devolver: ");
                Pelicula pelicula = videoClub.buscarPelicula(tituloDevolver);
                if (pelicula == null) {
                    IO.println("No existe ninguna pelicula activa con ese titulo.");
                } else {
                    String dni = MiUtils.comprobarPatronRepetidamente(dniPattern, "Indique el DNI del cliente: ");
                    Cliente cliente = videoClub.buscarCliente(dni);
                    if (cliente == null) {
                        IO.println("No existe ningun cliente activo con ese DNI.");
                    } else {
                        // Se comprueba ANTES de devolver, porque al devolver se borra la fecha de alquiler
                        boolean excedido = videoClub.haExcedidoTiempoAlquiler(pelicula);
                        if (videoClub.devolverPelicula(pelicula, cliente)) {
                            IO.println("La pelicula se ha devuelto correctamente.");
                            if (excedido) {
                                IO.println("ADVERTENCIA: se ha superado el tiempo maximo de 48 horas.");
                            }
                        } else {
                            IO.println("Este cliente no tiene alquilada esa pelicula.");
                        }
                    }
                }
            }

            case "6" -> {
                //DAR DE BAJA CLIENTE
                String dni = MiUtils.comprobarPatronRepetidamente(dniPattern, "Indique el DNI del cliente a dar de baja: ");
                Cliente cliente = videoClub.buscarCliente(dni);
                if (cliente == null) {
                    IO.println("No existe ningun cliente activo con ese DNI.");
                } else if (videoClub.darBajaCliente(cliente)) {
                    IO.println("El cliente se ha dado de baja correctamente.");
                }
            }

            case "7" -> {
                //DAR DE BAJA PELICULA
                String titulo = MiUtils.leerTextoPantalla("Indique el titulo de la pelicula a dar de baja: ");
                Pelicula pelicula = videoClub.buscarPelicula(titulo);
                if (pelicula == null) {
                    IO.println("No existe ninguna pelicula activa con ese titulo.");
                } else if (videoClub.darBajaPelicula(pelicula)) {
                    IO.println("La pelicula se ha dado de baja correctamente.");
                } else {
                    IO.println("No se puede dar de baja: esta alquilada.");
                }
            }

            case "8" -> IO.println("Gracias por usar nuestros servicios, el programa se cerrara a continuacion.");

            default -> IO.println("Por favor, introduzca una opcion valida.");
        }
    } while (!opcion.equals("8"));
}
