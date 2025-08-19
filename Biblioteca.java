package trabajo2;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class Biblioteca {
    private ArrayList<Libro> libros;
    private ArrayList<Usuario> usuarios;
    private ArrayList<String> historialPrestamos;

    // Guardamos el registro de préstamos: Libro -> Fecha límite
    private Map<Libro, Date> prestamos;

    public Biblioteca() {
        libros = new ArrayList<>();
        usuarios = new ArrayList<>();
        historialPrestamos = new ArrayList<>();
        prestamos = new HashMap<>();
    }

    // Registrar un libro
    public void registrarLibro(Libro libro) {
        libros.add(libro);
        System.out.println("📚 Libro registrado: " + libro.getTitulo());
    }

    // Registrar un usuario
    public void registrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
        System.out.println("👤 Usuario registrado: " + usuario.getNombre());
    }

    // Prestar libro (por defecto 1 minuto de préstamo)
    public void prestarLibro(Usuario usuario, Libro libro) {
        if (libro.getDisponibilidad() && usuario.getLibrosPrestados().size() < 3) {
            usuario.agregarPrestamo(libro);

            // Fecha límite de devolución (1 minuto después de hoy)
            Date fechaLimite = new Date(System.currentTimeMillis() + (60 * 1000));
            prestamos.put(libro, fechaLimite);

            historialPrestamos.add("📖 Libro '" + libro.getTitulo() + "' prestado a " 
                                   + usuario.getNombre() + " | Fecha límite: " + fechaLimite);
        } else {
            System.out.println("⚠️ No se puede prestar el libro.");
        }
    }

    // Devolver libro (calcular multa si hay retraso)
    public void devolverLibro(Usuario usuario, Libro libro) {
        if (usuario.getLibrosPrestados().contains(libro)) {
            usuario.devolverLibro(libro);

            Date fechaLimite = prestamos.get(libro);
            Date hoy = new Date();

            if (hoy.after(fechaLimite)) {
                long minutosRetraso = (hoy.getTime() - fechaLimite.getTime()) / (1000 * 60);
                long multa = minutosRetraso * 500; // 500 pesos por cada minuto
                System.out.println("⚠️ El libro fue devuelto con " + minutosRetraso + " minutos de retraso.");
                System.out.println("💰 Multa a pagar: $" + multa);
            } else {
                System.out.println("✅ Libro devuelto a tiempo, sin multa.");
            }

            prestamos.remove(libro);
            historialPrestamos.add("🔄 Libro '" + libro.getTitulo() + "' devuelto por " 
                                   + usuario.getNombre() + " | Fecha devolución: " + hoy);
        } else {
            System.out.println("⚠️ El usuario no tiene este libro prestado.");
        }
    }

    // Mostrar todos los libros disponibles
    public void mostrarLibrosDisponibles() {
        System.out.println("📚 Libros disponibles:");
        for (Libro libro : libros) {
            if (libro.getDisponibilidad()) {
                libro.mostrarDatos();
                System.out.println("-------------------");
            }
        }
    }

    // Mostrar usuarios registrados
    public void mostrarUsuarios() {
        System.out.println("👥 Usuarios registrados:");
        for (Usuario usuario : usuarios) {
            usuario.mostrarDatos();
            System.out.println("-------------------");
        }
    }

    // Mostrar historial de préstamos
    public void mostrarHistorialPrestamos() {
        System.out.println("📜 Historial de préstamos:");
        for (String registro : historialPrestamos) {
            System.out.println(registro);
        }
    }

    // Getters
    public ArrayList<Libro> getLibros() {
        return libros;
    }

    public ArrayList<Usuario> getUsuarios() {
        return usuarios;
    }
}