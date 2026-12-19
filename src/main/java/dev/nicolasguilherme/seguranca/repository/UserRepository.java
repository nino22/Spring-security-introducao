package dev.nicolasguilherme.seguranca.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;

import dev.nicolasguilherme.seguranca.entity.User;
import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
	Optional<UserDetails> findUserByEmail(String username);

	User findByEmail(String email);
    Optional<User> findByEmailAndPassword(String email, String password);


	boolean existsByEmail(String email);
}
