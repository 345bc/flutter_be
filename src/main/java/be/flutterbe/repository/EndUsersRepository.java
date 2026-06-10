package be.flutterbe.repository;

import be.flutterbe.model.EndUsers;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EndUsersRepository extends JpaRepository<EndUsers, Integer> {
    List<EndUsers> findByUserId(Integer userId);
}
