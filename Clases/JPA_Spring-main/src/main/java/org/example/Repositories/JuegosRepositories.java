package org.example.Repositories;

import org.example.Model.Juegos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Ejecuta la logica (ir a la base de datos, escribir el select y retornarlo)
@Repository
public interface JuegosRepositories extends JpaRepository<Juegos, Long> {
}
