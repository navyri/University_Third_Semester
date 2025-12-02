package org.example.Services;

import org.example.Model.Estudiante;
import org.example.Respositories.EstudianteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EstudianteService {

    @Autowired
    private EstudianteRepository estudianteRepository;

    public List<Estudiante> getAllStudents(){
        return estudianteRepository.findAll();
    }

}
