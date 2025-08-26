package com.example.My_Users.repository;
import com.example.My_Users.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
   Optional<User> findByEmailAndMypassword(String email, String mypassword);
   Optional<User> findByEmail(String email);

}