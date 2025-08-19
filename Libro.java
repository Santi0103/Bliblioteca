package trabajo2;

public class Libro {
    public String titulo;
    public String autor;
    public Integer codigo;
    public Boolean disponibilidad; 

    public Libro(String titulo, String autor, Integer codigo, Boolean disponibilidad){
        this.titulo = titulo;
        this.autor = autor;
        this.codigo = codigo;
        this.disponibilidad = disponibilidad;
    }

    public void mostrarDatos() {
        System.out.println("El titulo del libro es: " + titulo);
        System.out.println("El autor del libro es: " + autor);
        System.out.println("El codigo del libro es: " + codigo);
        System.out.println("Estado: " + (disponibilidad ? "Disponible" : "Prestado"));
    }

    public void marcarPrestado() {
        disponibilidad = false;
    }

    public void marcarDisponible() {
        disponibilidad = true;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public Integer getCodigo() {
        return codigo;
    }

    public Boolean getDisponibilidad() {
        return disponibilidad;
    }
}
