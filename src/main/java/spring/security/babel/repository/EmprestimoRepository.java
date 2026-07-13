package spring.security.babel.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import spring.security.babel.entity.Emprestimo;

public interface EmprestimoRepository extends JpaRepository<Emprestimo, UUID>{

}
