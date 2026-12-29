package com.itassistant.repository;

import com.itassistant.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    /** Busca o usuário pelo e-mail de login. */
    Optional<User> findByEmailIgnoreCase(String email);

    /** Verifica a unicidade do e-mail antes de registrar. */
    boolean existsByEmailIgnoreCase(String email);
}
