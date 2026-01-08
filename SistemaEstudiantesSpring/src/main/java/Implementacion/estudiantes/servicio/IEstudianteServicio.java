package Implementacion.estudiantes.servicio;

import Implementacion.estudiantes.modelo.Estudiante;

import java.util.List;

public interface IEstudianteServicio {
    public List<Estudiante> getEstudiantes();
    public Estudiante getEstudiante(Integer id);
    public void guardarEstudiante (Estudiante estudiante);
    public void borrarEstudiante(Estudiante estudiante);


}
