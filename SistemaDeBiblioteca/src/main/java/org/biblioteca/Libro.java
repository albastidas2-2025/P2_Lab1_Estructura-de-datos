package org.biblioteca;

public class Libro {
    private int idLibro;
    private String titulo;
    private String autor;
    private String categoria;

    public Libro(int idLibro, String titulo, String autor, String categoria) {
        this.idLibro   = idLibro;
        this.titulo    = titulo;
        this.autor     = autor;
        this.categoria = categoria;
    }

    // Getters
    public int    getIdLibro()    { return idLibro;    }
    public String getTitulo()     { return titulo;     }
    public String getAutor()      { return autor;      }
    public String getCategoria()  { return categoria;  }

    // Setters
    public void setIdLibro(int idLibro)       { this.idLibro   = idLibro;   }
    public void setTitulo(String titulo)      { this.titulo    = titulo;    }
    public void setAutor(String autor)        { this.autor     = autor;     }
    public void setCategoria(String cat)      { this.categoria = cat;       }

    @Override
    public String toString() {
        return "[" + idLibro + "] " + titulo + " — " + autor + " (" + categoria + ")";
    }
}