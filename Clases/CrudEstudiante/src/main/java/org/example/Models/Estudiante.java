package org.example.Models;
import javax.persistence.*;

import lombok.Data;
import lombok.NoArgsConstructor;

@Entity // Palabra clave, tomar la clase como tabla en la base de datos
@Table(name="estudiantes") // Darle un nuevo nombre a la clase para la tabla de datos
@Data // Exportar clase
@NoArgsConstructor // No se necesitan argumentos

public class Estudiante {

    @Id // Asignar primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Se autoincrementa de manera automatica
    private long id;

    private String nombre;
    private String apellido;
    private String email;

    // CONSTRUCTOR
    public Estudiante(long id, String nombre, String apellido, String email) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
    }

    // GETTERS & SETTERS
    public long getId() {
        return this.id;
    }

    public void setId(long id) {
        this.id = this.id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = this.nombre;
    }

    public String getApellido() {
        return this.apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = this.apellido;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = this.email;
    }
}
