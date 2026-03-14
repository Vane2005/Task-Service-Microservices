package co.edu.univalle.taskservice.aplicacion.usecase;

import co.edu.univalle.taskservice.dominio.Task;
import co.edu.univalle.taskservice.infraestructura.repositorio.TaskRepository;
import org.springframework.stereotype.Component;

@Component
public class CreateTaskUseCase {
    private final TaskRepository repository;

    public CreateTaskUseCase(TaskRepository repository){
        this.repository = repository;
    }

    public Task ejecutar(Task task){
        // Lanzar excepcion en caso de ser una tarea invalida
        if(task.getTitulo() == null || task.getTitulo().isBlank()){
            throw new RuntimeException("El titulo no puede estar vacio");
        }
        return repository.save(task);
    }
}
