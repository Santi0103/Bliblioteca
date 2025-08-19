package trabajo2;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();

        int opcion;
        do {
            System.out.println("\n===== MENÚ BIBLIOTECA =====");
            System.out.println("1. Registrar libro");
            System.out.println("2. Registrar usuario");
            System.out.println("3. Prestar libro");
            System.out.println("4. Devolver libro");
            System.out.println("5. Mostrar libros disponibles");
            System.out.println("6. Mostrar usuarios");
            System.out.println("7. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            System.out.println("");
            sc.nextLine();

            switch (opcion) {
                case 1: // Registrar libro
                    System.out.print("Ingrese título: ");
                    String titulo = sc.nextLine();
                    System.out.print("Ingrese autor: ");
                    String autor = sc.nextLine();
                    System.out.print("Ingrese código: ");
                    int codigo = sc.nextInt();
                    sc.nextLine();

                    Libro libro = new Libro(titulo, autor, codigo, true);
                    biblioteca.registrarLibro(libro);
                    break;

                case 2: // Registrar usuario
                    System.out.print("Ingrese nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Ingrese ID de usuario: ");
                    int idUsuario = sc.nextInt();
                    sc.nextLine();

                    Usuario usuario = new Usuario(nombre, idUsuario);
                    biblioteca.registrarUsuario(usuario);
                    break;

                case 3: // Prestar libro
                    System.out.print("Ingrese ID usuario: ");
                    int idU = sc.nextInt();
                    System.out.print("Ingrese código libro: ");
                    int codL = sc.nextInt();

                    Usuario usuPrestamo = null;
                    for (Usuario u : biblioteca.getUsuarios()) {
                        if (u.getIdUsuario() == idU) {
                            usuPrestamo = u;
                            break;
                        }
                    }

                    Libro libroPrestamo = null;
                    for (Libro l : biblioteca.getLibros()) {
                        if (l.getCodigo() == codL) {
                            libroPrestamo = l;
                            break;
                        }
                    }

                    if (usuPrestamo != null && libroPrestamo != null) {
                        biblioteca.prestarLibro(usuPrestamo, libroPrestamo);
                    } else {
                        System.out.println("⚠️ Usuario o libro no encontrado.");
                    }
                    break;

                case 4: // Devolver libro
                    System.out.print("Ingrese ID usuario: ");
                    int idUD = sc.nextInt();
                    System.out.print("Ingrese código libro: ");
                    int codLD = sc.nextInt();

                    Usuario usuDevolucion = null;
                    for (Usuario u : biblioteca.getUsuarios()) {
                        if (u.getIdUsuario() == idUD) {
                            usuDevolucion = u;
                            break;
                        }
                    }

                    Libro libroDevolucion = null;
                    for (Libro l : biblioteca.getLibros()) {
                        if (l.getCodigo() == codLD) {
                            libroDevolucion = l;
                            break;
                        }
                    }

                    if (usuDevolucion != null && libroDevolucion != null) {
                        biblioteca.devolverLibro(usuDevolucion, libroDevolucion);
                    } else {
                        System.out.println("⚠️ Usuario o libro no encontrado.");
                    }
                    break;

                case 5: // Mostrar libros
                    biblioteca.mostrarLibrosDisponibles();
                    break;

                case 6: // Mostrar usuarios
                    biblioteca.mostrarUsuarios();
                    break;

                case 7:
                    System.out.println("👋 Saliendo del sistema...");
                    break;

                default:
                    System.out.println("⚠️ Opción inválida.");
            }
        } while (opcion != 7);

        sc.close();
    }
}
