package spring.security.babel.controler;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import spring.security.babel.controler.dtos.CreateUserDto;
import spring.security.babel.controler.dtos.LogarUserDto;
import spring.security.babel.controler.dtos.LoginResponse;
import spring.security.babel.entity.User;
import spring.security.babel.service.UserService;





@RestController
public class UserController {
    
    private final UserService userService;


    
    public UserController(UserService userService) {
        this.userService = userService;
    }


    @PostMapping("/cadastro")
    public ResponseEntity<Void> criarUsuario(@RequestBody CreateUserDto createUserDto) {
        userService.criarUsuario(createUserDto);
        return ResponseEntity.ok().build();
    }
    
    @PostMapping("/logar")
    public ResponseEntity<LoginResponse> login(@RequestBody LogarUserDto logarUserDto) {
        var response = userService.logar(logarUserDto);

        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/listar")
    @PreAuthorize("hasAuthority('SCOPE_ADMIN')")
    public ResponseEntity<List<User>> listarUsuarios() {
        var listaUsuarios = userService.listarUsuarios();
        return ResponseEntity.ok(listaUsuarios);
    }
    
    @GetMapping("/{userId}")
    @PreAuthorize("hasAuthority('SCOPE_ADMIN')")
    public ResponseEntity<User> getUserById(@PathVariable("userId") String userId){
        var user = userService.getUserById(userId);
        return ResponseEntity.ok(user);
    }
    
    @DeleteMapping("/delete/{userId}")
    @PreAuthorize("hasAuthority('SCOPE_ADMIN')")
    public ResponseEntity<Void> DeleteUserById(@PathVariable("userId") String userId){
        userService.deletarUsuario(userId);
        return ResponseEntity.ok().build();
    }

}
