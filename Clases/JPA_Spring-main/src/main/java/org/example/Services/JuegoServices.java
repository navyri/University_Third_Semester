package org.example.Services;
import org.example.Model.Juegos;
import org.example.Repositories.JuegosRepositories;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// Incorporar toda la logica CRUD
// Ejecuta las operaciones hacia la base de datos
@Service
public class JuegoServices {

    @Autowired
    private JuegosRepositories juegosRepositories;

    public List<Juegos> getAllJuegos(){
        return juegosRepositories.findAll();
    }

    public Juegos saveJuego(Juegos juegos){
        return juegosRepositories.save(juegos); // insert into videojuegos (categoria,nombre_videojuego,plataforma) values (?,?,?)
    }

    public Optional<Juegos> getJuegoById(Long Id) {
        return juegosRepositories.findById(Id);
    }

    public Juegos updateJuegoInfo (Long Id, Juegos nuevaInfoJuegos){
        return juegosRepositories.findById(Id).map(
                juegos -> {
                    juegos.setNombreVideojuego(nuevaInfoJuegos.getNombreVideojuego());
                    juegos.setCategoria(nuevaInfoJuegos.getCategoria());
                    juegos.setPlataforma(nuevaInfoJuegos.getPlataforma());
                    return juegosRepositories.save(juegos);
                }
        ).orElse(null);
    }

    public boolean deleteJuegoInfo(Long Id) {
        if (juegosRepositories.existsById(Id)) {
            juegosRepositories.deleteById(Id);
            return true;
        } else {
            return false;
        }
    }


}
