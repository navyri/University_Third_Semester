package org.example.Model;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity // Es una entidad (tabla de la base de datos)
@Table(name = "Videojuegos") // Nombre de la tabla
@Data
@NoArgsConstructor
public class Juegos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    private String nombreVideojuego;
    private String categoria;
    private String plataforma;

    // CONSTRUCTOR
    public Juegos(Long Id, String nombreVideojuego, String categoria, String plataforma) {
        this.Id = Id;
        this.nombreVideojuego = nombreVideojuego;
        this.categoria = categoria;
        this.plataforma = plataforma;
    }

    // GETTERS & SETTER
    public Long getId() {
        return this.Id;
    }

    public void setId(Long Id) {
        this.Id = Id;
    }

    public String getNombreVideojuego() {
        return this.nombreVideojuego;
    }

    public void setNombreVideojuego(String nombreVideojuego) {
        this.nombreVideojuego = nombreVideojuego;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }
}
