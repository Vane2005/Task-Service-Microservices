package co.edu.univalle.taskservice.infraestructura.repositorio;

import co.edu.univalle.taskservice.dominio.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

}
