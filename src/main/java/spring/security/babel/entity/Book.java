package spring.security.babel.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name="books")
public class Book {
    
    private UUID bookId;
}
