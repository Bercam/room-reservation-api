package com.example.demo.repository;

import com.example.demo.model.Usuario;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRespository extends JpaRepository<Usuario,Long> {
    boolean existsByEmail(@Valid String email);
}
