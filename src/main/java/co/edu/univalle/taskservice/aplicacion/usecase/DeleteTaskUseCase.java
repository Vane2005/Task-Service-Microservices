package co.edu.univalle.taskservice.aplicacion.usecase;

import co.edu.univalle.taskservice.infraestructura.repositorio.TaskRepository;
import org.springframework.stereotype.Component;

@Component
public class DeleteTaskUseCase {
    private final TaskRepository repository;

    public DeleteTaskUseCase(TaskRepository repository){
        this.repository = repository;
    }

    public void ejecutar(Long id){
        if (!repository.existsById(id)){
            throw new RuntimeException("Tarea no encontrada");
        }
        repository.deleteById(id);
    }
}
