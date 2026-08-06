package spring.security.babel.controler;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletResponse;
import spring.security.babel.controler.dtos.CreateAdmDto;
import spring.security.babel.controler.dtos.CreateEmprestimoAdminDto;
import spring.security.babel.controler.dtos.CreateEmprestimoBasicDto;
import spring.security.babel.controler.dtos.CreateUserDto;
import spring.security.babel.controler.dtos.EmprestimoAllInfoDto;
import spring.security.babel.controler.dtos.EmprestimosByUserIdDto;
import spring.security.babel.controler.dtos.EmprestimosItemListDto;
import spring.security.babel.controler.dtos.LoginRequestDto;
import spring.security.babel.controler.dtos.LoginResponseDto;
import spring.security.babel.controler.dtos.UserResponseDto;
import spring.security.babel.service.UserService;







@RestController
@RequestMapping("/user")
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
    public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto logarUserDto, HttpServletResponse response) {
        var token = userService.logar(logarUserDto);
        
        return ResponseEntity.ok(token);
    }
    
    @PostMapping("/cadastro/adm")
    @PreAuthorize("hasAuthority('SCOPE_SUPERVISOR')")
    public ResponseEntity<Void> criarAdmin(@RequestBody CreateAdmDto createAdmDto) {
        userService.registrarAdmin(createAdmDto);

        return ResponseEntity.ok().build();
    }
    

    @GetMapping("/listar")
    @PreAuthorize("hasAnyAuthority('SCOPE_ADMIN', 'SCOPE_SUPERVISOR')")
    public ResponseEntity<List<UserResponseDto>> listarUsuarios() {
        var listaUsuarios = userService.listarUsuarios();
        return ResponseEntity.ok(listaUsuarios);
    }
    
    @GetMapping("/{userId}")
    @PreAuthorize("hasAnyAuthority('SCOPE_ADMIN', 'SCOPE_SUPERVISOR')")
    public ResponseEntity<UserResponseDto> getUserById(@PathVariable("userId") String userId){
        var user = userService.getUserById(userId);
        return ResponseEntity.ok(user);
    }
    
    @DeleteMapping("/delete/{userId}")
    @PreAuthorize("hasAuthority('SCOPE_ADMIN', 'SCOPE_SUPERVISOR')")
    public ResponseEntity<Void> deleteUserById(@PathVariable("userId") String userId){
        userService.deletarUsuario(userId);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/emprestimo")
    @PreAuthorize("hasAnyAuthority('SCOPE_ADMIN', 'SCOPE_BASIC', 'SCOPE_SUPERVISOR')")
    public ResponseEntity<Void> emprestarLivroBase(@AuthenticationPrincipal Jwt jwt, @RequestBody CreateEmprestimoBasicDto emprestimoRequestDto) {
        String userId = jwt.getSubject();
        userService.associarPessoa_Livro_ById(userId, emprestimoRequestDto.bookId());
        
        return ResponseEntity.ok().build();
    }
    
    @PostMapping("/emprestimo/admin")
    @PreAuthorize("hasAnyAuthority('SCOPE_ADMIN', 'SCOPE_SUPERVISOR')")
    public ResponseEntity<Void> emprestarLivroAdmin(@RequestBody CreateEmprestimoAdminDto emprestimoRequestDto) {
        userService.associarPessoa_Livro_ById(emprestimoRequestDto.userId(), emprestimoRequestDto.bookId());
        
        return ResponseEntity.ok().build();
    }

    @GetMapping("/emprestimo")
    @PreAuthorize("hasAnyAuthority('SCOPE_ADMIN', 'SCOPE_BASIC', 'SCOPE_SUPERVISOR')")
    public ResponseEntity<List<EmprestimosByUserIdDto>> verEmprestimoPeloUsuario(@AuthenticationPrincipal Jwt jwt) {
        var lista = userService.listarLivrosDoUsuario(jwt.getSubject());
        return ResponseEntity.ok(lista);
    }
    
    @GetMapping("/listaremprestimos")
    @PreAuthorize("hasAnyAuthority('SCOPE_ADMIN', 'SCOPE_SUPERVISOR')")
    public ResponseEntity<List<EmprestimosItemListDto>> listarEmprestimosAtivos() {
        var lista = userService.listarTodosEmprestimos();
        return ResponseEntity.ok(lista);
    }
    
    @GetMapping("/emprestimo/{emprestimoId}")
    @PreAuthorize("hasAnyAuthority('SCOPE_ADMIN', 'SCOPE_SUPERVISOR')")
    public ResponseEntity<EmprestimoAllInfoDto> verEmprestimoUnico(@PathVariable ("emprestimoId") String emprestimoId) {
        var emprestimo = userService.verUnicoEmprestimo(emprestimoId);
        return ResponseEntity.ok(emprestimo);
    }
}
