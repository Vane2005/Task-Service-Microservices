package co.edu.univalle.taskservice.infraestructura.controlador;

import co.edu.univalle.taskservice.aplicacion.usecase.CompleteTaskUseCase;
import co.edu.univalle.taskservice.aplicacion.usecase.CreateTaskUseCase;
import co.edu.univalle.taskservice.aplicacion.usecase.DeleteTaskUseCase;
import co.edu.univalle.taskservice.aplicacion.usecase.GetAllTasksUseCase;
import co.edu.univalle.taskservice.dominio.Task;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final CreateTaskUseCase createTask;
    private final CompleteTaskUseCase completeTask;
    private final DeleteTaskUseCase deleteTask;
    private final GetAllTasksUseCase getAllTasks;

    public TaskController(
            CreateTaskUseCase createTask,
            CompleteTaskUseCase completeTask,
            DeleteTaskUseCase deleteTask,
            GetAllTasksUseCase getAllTasks
    ){
        this.completeTask = completeTask;
        this.createTask = createTask;
        this.deleteTask = deleteTask;
        this.getAllTasks = getAllTasks;
    }

    @PostMapping
    public ResponseEntity<Task> crear(@RequestBody Task task){
        return ResponseEntity.ok(createTask.ejecutar(task));
    }

    @GetMapping
    public ResponseEntity<List<Task>> listar(){
        return ResponseEntity.ok(getAllTasks.ejecutar());
    }

    @PatchMapping("/{id}/completar")
    public ResponseEntity<Task> completar(@PathVariable Long id){
        return ResponseEntity.ok(completeTask.ejecutar(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Task> eliminar(@PathVariable Long id){
        deleteTask.ejecutar(id);
        return ResponseEntity.noContent().build();
    }
}
