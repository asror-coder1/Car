package asror_uz.repository;

import asror_uz.model.Car;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarRepo extends JpaRepository<Car , Long> {

    boolean existsByName(String name);
}
