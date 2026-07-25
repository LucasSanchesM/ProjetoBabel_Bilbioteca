package spring.security.babel.entity;

import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_roles")
public class Role {
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="role_id")
    private Long roleId;

    @Column(name="nome")
    private String nome;

    @ManyToMany(mappedBy="roles")
    @JsonIgnoreProperties("roles")
    private Set<User> user;

    

    public Long getRoleId() {
        return roleId;
    }



    public void setRoleId(Long roleId) {
        this.roleId = roleId;
    }



    public String getNome() {
        return nome;
    }



    public void setNome(String nome) {
        this.nome = nome;
    }



    public Set<User> getUser() {
        return user;
    }



    public void setUser(Set<User> user) {
        this.user = user;
    }



    public enum Values{
        BASIC(0L),
        ADMIN(1L),
        SUPERVISOR(2L);

        long roleId;

        Values(Long roleId){
            this.roleId = roleId;
        }

        public long getRoleId() {
            return roleId;
        }
        
    }
}
