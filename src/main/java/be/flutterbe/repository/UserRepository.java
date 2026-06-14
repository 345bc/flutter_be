package be.flutterbe.repository;

import be.flutterbe.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> {
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
    Optional<User> findByName(String name);

    @Transactional
    @Procedure("sp_delete_user_transaction")
    void deleteUserStoredProcedure(Integer userId);
}
