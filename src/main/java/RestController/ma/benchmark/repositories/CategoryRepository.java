package RestController.ma.benchmark.repositories;

import RestController.ma.benchmark.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {

}
