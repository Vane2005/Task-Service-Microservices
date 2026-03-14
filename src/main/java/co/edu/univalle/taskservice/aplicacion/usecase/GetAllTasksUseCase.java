package co.edu.univalle.taskservice.aplicacion.usecase;

import co.edu.univalle.taskservice.dominio.Task;
import co.edu.univalle.taskservice.infraestructura.repositorio.TaskRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class GetAllTasksUseCase {
    private final TaskRepository repository;

    public GetAllTasksUseCase(TaskRepository repository){
        this.repository = repository;
    }

    public List<Task> ejecutar(){
        return repository.findAll();
    }

}
