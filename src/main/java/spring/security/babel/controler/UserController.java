package spring.security.babel.controler;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import spring.security.babel.controler.dtos.CreateUserDto;
import spring.security.babel.controler.dtos.LogarUserDto;
import spring.security.babel.controler.dtos.LoginResponse;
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
    

}
