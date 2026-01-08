package Implementacion.estudiantes.servicio;

import Implementacion.estudiantes.modelo.Estudiante;
import Implementacion.estudiantes.repositorio.EstudianteRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EstudianteServicio implements IEstudianteServicio {

    @Autowired
    private EstudianteRepositorio estudianteRepositorio;

    @Override
    public List<Estudiante> getEstudiantes() {
        return estudianteRepositorio.findAll();
    }

    @Override
    public Estudiante getEstudiante(Integer id) {
        return estudianteRepositorio.findById(id).orElse(null);
    }

    @Override
    public void guardarEstudiante(Estudiante estudiante) {
        estudianteRepositorio.save(estudiante);
    }

    @Override
    public void borrarEstudiante(Estudiante estudiante) {
        estudianteRepositorio.delete(estudiante);
    }
}
