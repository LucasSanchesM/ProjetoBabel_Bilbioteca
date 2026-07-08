package spring.security.babel.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import spring.security.babel.entity.Role;


public interface RoleRepository extends JpaRepository<Role, Long>{
    Role findByNome(String nome);
}
