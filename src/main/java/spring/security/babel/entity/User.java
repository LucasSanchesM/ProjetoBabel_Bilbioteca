package spring.security.babel.entity;

import java.time.Instant;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name= "tb_users")
public class User {
    @Id
    @GeneratedValue(strategy=GenerationType.UUID)
    @Column(name="user_id")
    private UUID userId;

    @Column(name="nome")
    private String nome;

    @Column(name="email")
    private String email;

    @Column(name="password")
    private String password;

    @ManyToMany
    @JoinTable(
        name="tb_user_book",
        joinColumns = @JoinColumn(name="user_id"),
        inverseJoinColumns= @JoinColumn(name="book_id")
    )
    private List<Book> livrosEmprestados;

    @ManyToMany
    @JoinTable(
        name="tb_user_role",
        joinColumns= @JoinColumn(name="user_id"),
        inverseJoinColumns= @JoinColumn(name="role_id")
    )
    @JsonIgnoreProperties("user")
    private Set<Role> roles;

    @Column(name="creation_timestamp")
    private Instant creationTimeStamp;

    public User() {
    }
    
    public User(UUID userId, String nome, String email, String password, List<Book> livrosEmprestados, Set<Role> roles,
            Instant creationTimeStamp) {
        this.userId = userId;
        this.nome = nome;
        this.email = email;
        this.password = password;
        this.livrosEmprestados = livrosEmprestados;
        this.roles = roles;
        this.creationTimeStamp = creationTimeStamp;
    }
    

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public List<Book> getLivrosEmprestados() {
        return livrosEmprestados;
    }

    public void setLivrosEmprestados(List<Book> livrosEmprestados) {
        this.livrosEmprestados = livrosEmprestados;
    }

    public Instant getCreationTimeStamp() {
        return creationTimeStamp;
    }

    public void setCreationTimeStamp(Instant creationTimeStamp) {
        this.creationTimeStamp = creationTimeStamp;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public Set<Role> getRoles() {
        return roles;
    }

    public void setRoles(Set<Role> roles) {
        this.roles = roles;
    }

    public void emprestarLivro(Book book){
        this.livrosEmprestados.add(book);
    }
    
}
