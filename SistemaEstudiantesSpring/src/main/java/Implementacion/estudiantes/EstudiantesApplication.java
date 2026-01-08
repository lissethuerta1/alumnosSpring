package Implementacion.estudiantes;

import Implementacion.estudiantes.modelo.Estudiante;
import Implementacion.estudiantes.servicio.EstudianteServicio;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import javax.sql.DataSource;
import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class EstudiantesApplication implements CommandLineRunner {

    @Autowired
    private EstudianteServicio estudianteServicio;
    private static final Logger logger = LoggerFactory.getLogger(EstudiantesApplication.class);
    private String salto = System.lineSeparator();
    private Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        SpringApplication.run(EstudiantesApplication.class, args);

	}

    @Override
    public void run(String... args) throws Exception {
        var opcion = -1;

        do {
            opcion = getOpcionMenu();
            ejecutarOpcion(opcion);
            logger.info(salto);

        }while(opcion != 0);
    }

    public int getOpcionMenu(){
        logger.info(salto);
        logger.info("""
                *****Sistema de estudiantes******
                1. Agregar estudiante
                2. Modificar estudiante
                3. Borrar estudiante
                4. Consultar un estudiante
                5. Listar estudiantes
                0. Salir
                Seleccione una opción: """);

        return Integer.parseInt(scanner.nextLine());
    }

    public void ejecutarOpcion(int opcion){
        switch (opcion){
            case 1 -> agregarEstudiante();
            case 2 -> modificarEstudiante();
            case 3 -> borrarEstudiante();
            case 4 -> consultarEstudiante();
            case 5 -> listarEstudiantes();
            case 0 -> logger.info("******Bye Bye*****");
            default -> throw new IllegalStateException("Valor inesperado: " +  opcion);
        }
    }

    public void agregarEstudiante(){
        logger.info("Agregar nuevo estudiante" + salto);
        estudianteServicio.guardarEstudiante(leerDatosEstudiante(null));
        logger.info("Estudiante agregado correctamente" + salto);
    }

    public Estudiante leerDatosEstudiante(Integer id){
        Estudiante estudiante = new Estudiante();
        estudiante.setIdEstudiante(id);

        logger.info("Inserte los siguientes datos del estudiante: " + salto);
        logger.info("Nombre: ");
        estudiante.setNombre(scanner.nextLine());

        logger.info("Apellido materno: ");
        estudiante.setApellidoMaterno(scanner.nextLine());

        logger.info("Apellido paterno: ");
        estudiante.setApellidoPaterno(scanner.nextLine());

        logger.info("Correo electronico: ");
        estudiante.setCorreoElectronico(scanner.nextLine());

        logger.info("Telefono: ");
        estudiante.setTelefono(scanner.nextLine());

        return estudiante;
    }

    public void modificarEstudiante(){
        logger.info("Modificar los datos de un estudiante" + salto);
        var id = leerId("modificar");

        estudianteServicio.guardarEstudiante(leerDatosEstudiante(id));
        logger.info("Estudiante" + id + " modificado correctamente");
    }

    public void borrarEstudiante(){
        logger.info("Borrar un estudiante" + salto);
        var id = leerId("borrar");

        var estudiante = new Estudiante();
        estudiante.setIdEstudiante(id);

        estudianteServicio.borrarEstudiante(estudiante);
        logger.info("Estudiante" + id + " borrado correctamente");
    }

    public void consultarEstudiante(){
        logger.info("Consultar un estudiante" + salto);
        var id = leerId("consultar");
        Estudiante estudiante = estudianteServicio.getEstudiante(id);

        if (estudiante != null) {
            logger.info(estudiante.toString() + salto);
        }else {
            logger.info("Estudiante" + id + " no existe" + salto);
        }
    }

    public void listarEstudiantes(){
        logger.info("Listar estudiantes" + salto);
        List<Estudiante> listaEstudiantes = estudianteServicio.getEstudiantes();

        listaEstudiantes.forEach(e -> logger.info(e.toString() + salto));
    }

    public Integer leerId(String operacion){
        logger.info("Leer el id del estudiante " + operacion + ": ");

        return Integer.parseInt(scanner.nextLine());
    }

    //@Bean
    CommandLineRunner runner(DataSource dataSource) {
        return args -> {
            System.out.println("Conexión exitosa: " + dataSource.getConnection().getMetaData().getURL());
        };
    }
}
