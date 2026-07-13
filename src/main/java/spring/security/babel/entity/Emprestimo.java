package spring.security.babel.entity;

import java.time.Instant;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="tb_emprestimos")
public class Emprestimo {
    
    @Id
    @GeneratedValue(strategy=GenerationType.UUID)
    private UUID emprestimoId;
    
    @ManyToOne
    @JoinColumn(name = "user_Id")
    private User user;

    @ManyToOne
    @JoinColumn(name="book_id")
    private Book book;

    @Column(name= "data_emprestimo")
    private Instant dataEmprestimo;

    public Emprestimo() {
    }

    public Emprestimo(UUID emprestimoId, User user, Book book, Instant dataEmprestimo) {
        this.emprestimoId = emprestimoId;
        this.user = user;
        this.book = book;
        this.dataEmprestimo = dataEmprestimo;
    }

    public UUID getEmprestimoId() {
        return emprestimoId;
    }

    public void setEmprestimoId(UUID emprestimoId) {
        this.emprestimoId = emprestimoId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public Instant getDataEmprestimo() {
        return dataEmprestimo;
    }

    public void setDataEmprestimo(Instant dataEmprestimo) {
        this.dataEmprestimo = dataEmprestimo;
    }

    
}
