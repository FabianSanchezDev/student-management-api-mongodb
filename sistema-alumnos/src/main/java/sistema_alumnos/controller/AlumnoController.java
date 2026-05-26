package sistema_alumnos.controller;

import sistema_alumnos.model.Alumno;
import sistema_alumnos.repository.AlumnoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // Le dice a Spring que esto es una API
@RequestMapping("/api/alumnos") // La dirección URL para entrar
public class AlumnoController {

    @Autowired // "Conecta" automáticamente el repositorio aquí
    private AlumnoRepository alumnoRepository;

    // MÉTODO PARA VER TODOS LOS ALUMNOS
    @GetMapping
    public List<Alumno> listarTodos() {
        return alumnoRepository.findAll();
    }

    // MÉTODO PARA GUARDAR UN ALUMNO
    @PostMapping
    public Alumno guardar(@RequestBody Alumno alumno) {
        return alumnoRepository.save(alumno);   
    }

// MÉDOTODO PARA ACTUALIZAR (PUT)
    @PutMapping("/{id}")
    // 1. Cambiamos Long por String id
    public Alumno actualizar(@PathVariable String id, @RequestBody Alumno alumnoDetalles) {
        Alumno alumno = alumnoRepository.findById(id).orElseThrow();
        alumno.setNombre(alumnoDetalles.getNombre());
        return alumnoRepository.save(alumno);
    }

    // MÉTODO PARA ELIMINAR (DELETE)
    @DeleteMapping("/{id}")
    // 2. Cambiamos int por String id
    public void eliminar(@PathVariable String id) {
        alumnoRepository.deleteById(id);
    }
      
}