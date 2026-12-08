
package tn.esprit.Tasks.repository;

import tn.esprit.Tasks.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}
