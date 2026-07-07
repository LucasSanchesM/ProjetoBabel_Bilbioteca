package spring.security.babel.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import spring.security.babel.entity.Book;

@Repository
public interface BookRepository extends JpaRepository<Book, UUID>{

}
