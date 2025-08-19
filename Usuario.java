package trabajo2;
import java.util.ArrayList;

public class Usuario {
    private String nombre;
    private Integer idUsuario;
    private ArrayList<Libro> librosPrestados;

    public Usuario(String nombre, Integer idUsuario) {
        this.nombre = nombre;
        this.idUsuario = idUsuario;
        this.librosPrestados = new ArrayList<>();
    }

    public void mostrarDatos() {
        System.out.println("Nombre: " + nombre);
        System.out.println("ID Usuario: " + idUsuario);
        if (librosPrestados.isEmpty()) {
            System.out.println("No tiene libros prestados.");
        } else {
            System.out.println("Libros prestados:");
            for (Libro libro : librosPrestados) {
                libro.mostrarDatos();
                System.out.println("-------------------");
            }
        }
    }

    public void agregarPrestamo(Libro libro) {
        if (librosPrestados.size() < 3 && libro != null && libro.disponibilidad) {
            librosPrestados.add(libro);
            libro.marcarPrestado();
            System.out.println("Libro prestado correctamente.");
        } else {
            System.out.println("No se puede prestar el libro (máximo 3 libros o libro no disponible).");
        }
    }

    public void devolverLibro(Libro libro) {
        if (librosPrestados.remove(libro)) {
            libro.marcarDisponible();
            System.out.println("Libro devuelto correctamente.");
        } else {
            System.out.println("El libro no está en la lista de préstamos.");
        }
    }

    public String getNombre() {
        return nombre;
    }

    public Integer getIdUsuario() {
        return idUsuario;
    }

    public ArrayList<Libro> getLibrosPrestados() {
        return librosPrestados;
    }
}
