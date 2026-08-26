package spring.security.babel.entity;

import java.time.Instant;
import java.util.Date;
import java.util.List;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "book_id")
    
    private UUID bookId;

    @Column(name="isbnBook")
    private String isbn;

    @Column(name = "titulo")
    private String titulo;

    @Column(name = "autor")
    private String autor;

    @Column(name = "ano_publicacao")
    private Integer anoPubli;

    @Column(name = "estoque")
    private Integer estoque;

    @ManyToMany(mappedBy = "book")
    private List<Emprestimo> emprestimos;

    @Column(name = "obetencao")
    private Date obtencao;

    @Column(name = "creation_timestamp")
    private Instant creationTimeStamp;

    public Book() {
    }

    public Book(UUID bookId, String isbn, String titulo, String autor, Integer anoPubli, Integer estoque,
            List<Emprestimo> emprestimos, Date obtencao, Instant creationTimeStamp) {
        this.bookId = bookId;
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.anoPubli = anoPubli;
        this.estoque = estoque;
        this.emprestimos = emprestimos;
        this.obtencao = obtencao;
        this.creationTimeStamp = creationTimeStamp;
    }

    

    public UUID getBookId() {
        return bookId;
    }

    public void setBookId(UUID bookId) {
        this.bookId = bookId;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public Integer getAnoPubli() {
        return anoPubli;
    }

    public void setAnoPubli(Integer anoPubli) {
        this.anoPubli = anoPubli;
    }

    public Integer getEstoque() {
        return estoque;
    }

    public void setEstoque(Integer estoque) {
        this.estoque = estoque;
    }

    public Instant getCreationTimeStamp() {
        return creationTimeStamp;
    }

    public void setCreationTimeStamp(Instant creationTimeStamp) {
        this.creationTimeStamp = creationTimeStamp;
    }

    public List<Emprestimo> getEmprestimos() {
        return emprestimos;
    }

    public void setEmprestimos(List<Emprestimo> emprestimos) {
        this.emprestimos = emprestimos;
    }



    public Date getObtencao() {
        return obtencao;
    }



    public void setObtencao(Date obtencao) {
        this.obtencao = obtencao;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

}
