package spring.security.babel.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import spring.security.babel.entity.Image;

public interface ImageRepository extends JpaRepository<Image, UUID>{
    Optional<Image> findByBookId(UUID bookId);
}
