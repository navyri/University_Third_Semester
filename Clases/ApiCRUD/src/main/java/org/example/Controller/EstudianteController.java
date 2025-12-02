package org.example.Controller;

import org.example.Model.Estudiante;
import org.example.Services.EstudianteService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/estudiantes")
public class EstudianteController {

    private EstudianteService objEstudianteService;

    @GetMapping
    public List<Estudiante> getAllEstudiantes(){
        return objEstudianteService.getAllStudents();
    }
}
