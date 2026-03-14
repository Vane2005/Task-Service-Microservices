package co.edu.univalle.taskservice.aplicacion.usecase;

import co.edu.univalle.taskservice.dominio.Task;
import co.edu.univalle.taskservice.infraestructura.repositorio.TaskRepository;
import org.springframework.stereotype.Component;

@Component
public class CompleteTaskUseCase {

    private final TaskRepository repository;

    public CompleteTaskUseCase(TaskRepository repository){
        this.repository = repository;
    }

    public Task ejecutar(Long id){
        Task task = repository.findById(id)
        .orElseThrow(() -> new RuntimeException("Tarea no encontrada"));
        task.setCompletada(true);
        return repository.save(task);
    }
}
