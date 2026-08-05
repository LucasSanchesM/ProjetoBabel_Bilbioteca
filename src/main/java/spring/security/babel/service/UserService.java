package spring.security.babel.service;

import java.time.Instant;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import spring.security.babel.controler.dtos.CreateAdmDto;
import spring.security.babel.controler.dtos.CreateEmprestimoDto;
import spring.security.babel.controler.dtos.CreateUserDto;
import spring.security.babel.controler.dtos.DadosGeraisDeEmprestimoDto;
import spring.security.babel.controler.dtos.EmprestimoAllInfoDto;
import spring.security.babel.controler.dtos.EmprestimosByUserIdDto;
import spring.security.babel.controler.dtos.EmprestimosItemListDto;
import spring.security.babel.controler.dtos.LoginRequestDto;
import spring.security.babel.controler.dtos.LoginResponseDto;
import spring.security.babel.controler.dtos.RoleReturnDto;
import spring.security.babel.controler.dtos.UserResponseDto;
import spring.security.babel.entity.Emprestimo;
import spring.security.babel.entity.Role;
import spring.security.babel.entity.Role.Values;
import spring.security.babel.entity.User;
import spring.security.babel.repository.BookRepository;
import spring.security.babel.repository.EmprestimoRepository;
import spring.security.babel.repository.RoleRepository;
import spring.security.babel.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtEncoder encoder;
    private final RoleRepository roleRepository;
    private final BookRepository bookRepository;
    private final EmprestimoRepository emprestimoRepository;

    

    

    public UserService(UserRepository userRepository, BCryptPasswordEncoder passwordEncoder, JwtEncoder encoder,
            RoleRepository roleRepository, BookRepository bookRepository, EmprestimoRepository emprestimoRepository) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.encoder = encoder;
        this.roleRepository = roleRepository;
        this.bookRepository = bookRepository;
        this.emprestimoRepository = emprestimoRepository;
    }

    public void criarUsuario(CreateUserDto createUserDto) {
        var emailExist = userRepository.existsByEmail(createUserDto.email());
        if (emailExist) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Este email ja existe.");
        }
        if (   createUserDto.nome() == null || createUserDto.nome().isBlank()
            || createUserDto.email() == null || createUserDto.email().isBlank()
            || createUserDto.password() == null || createUserDto.password().isBlank()){
                throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_ENTITY, "Todos os campos precisam estar preenchidos");
        }
        
        var user = new User();
        user.setNome(createUserDto.nome());
        user.setEmail(createUserDto.email());
        user.setPassword(passwordEncoder.encode(createUserDto.password()));
        user.setCreationTimeStamp(Instant.now());
        var role = roleRepository.findByNome(Values.BASIC.name());
        user.setRoles(Set.of(role));
        userRepository.save(user);
    }

    public UserResponseDto getUserById(String userId) {
        var user = userRepository.findById(UUID.fromString(userId))
                .orElseThrow(() -> (new ResponseStatusException(HttpStatus.NOT_FOUND)));

        List<EmprestimosByUserIdDto> listaEmprestimos = user.getEmprestimos().stream()
                                                            .map(emprestimo -> (new EmprestimosByUserIdDto(emprestimo.getBook().getBookId().toString(),
                                                                                                            emprestimo.getBook().getTitulo(),
                                                                                                            emprestimo.getBook().getAutor(),
                                                                                                            emprestimo.getBook().getAnoPubli(),
                                                                                                            emprestimo.getDataEmprestimo(),
                                                                                                            emprestimo.isDevolvido(),
                                                                                                            emprestimo.getDataDevolucao(),
                                                                                                            emprestimo.getEmprestimoId().toString()))).toList();

        return new UserResponseDto(
                                    user.getUserId().toString(),
                                    user.getNome(),
                                    user.getEmail(),
                                    user.getPassword(),
                                    getDadosGeraisEmprestimos(user),
                                    user.getRoles().stream().map(role -> new RoleReturnDto(role.getNome())).toList(),
                                    user.getCreationTimeStamp()
        );
    }

    public LoginResponseDto logar(LoginRequestDto logarUserDto) {
        var userExists = userRepository.findByEmail(logarUserDto.email());
        if (userExists.isEmpty() || !passwordEncoder.matches(logarUserDto.password(), userExists.get().getPassword())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED ,"emaill ou senha invalidos");
        }

        var now = Instant.now();
        var expiresIn = 3600L;

        var scopes = userExists.get()
                .getRoles()
                .stream()
                .map(Role::getNome)
                .collect(Collectors.joining(" "));

        var claims = JwtClaimsSet.builder()
                .issuer("backend_babel")
                .subject(userExists.get().getUserId().toString())
                .issuedAt(now)
                .claim("scope", scopes)
                .expiresAt(now.plusSeconds(expiresIn))
                .build();

        var jwtValue = encoder.encode(JwtEncoderParameters.from(claims)).getTokenValue();

        var response = new LoginResponseDto(jwtValue, expiresIn);

        return response;
    }

    public List<UserResponseDto> listarUsuarios() {

        return userRepository.findAll().stream()
                                .map(user -> (new UserResponseDto(user.getUserId().toString(),
                                                                        user.getNome(),
                                                                        user.getEmail(),
                                                                        user.getPassword(),
                                                                        getDadosGeraisEmprestimos(user),
                                                                        user.getRoles().stream().map(role -> new RoleReturnDto(role.getNome())).toList(),
                                                                        user.getCreationTimeStamp()))).toList();
    }

    public void deletarUsuario(String userId) {
        var userExist = userRepository.existsById(UUID.fromString(userId));

        if (userExist) {
            userRepository.deleteById(UUID.fromString(userId));
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }

    public void associarPessoa_Livro_ById(String userId, CreateEmprestimoDto emprestimoRequestDto) {
        var user = userRepository.findById(UUID.fromString(userId))
                .orElseThrow(() -> (new ResponseStatusException(HttpStatus.NOT_FOUND, "usuario ou livro inexistente")));
        var book = bookRepository.findById(UUID.fromString(emprestimoRequestDto.bookId()))
                .orElseThrow(() -> (new ResponseStatusException(HttpStatus.NOT_FOUND, "usuario ou livro inexistente")));

        if (book.getEstoque() <= book.getEmprestimos().size()) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_ENTITY, "Livro em falta no estoque");
        }
        var emprestimo = new Emprestimo();
        emprestimo.setBook(book);
        emprestimo.setDataEmprestimo(Instant.now());
        emprestimo.setUser(user);
        emprestimo.setDevolvido(false);

        emprestimoRepository.save(emprestimo);
    }

    public List<EmprestimosByUserIdDto> listarLivrosDoUsuario(String userId) {
        var user = userRepository.findById(UUID.fromString(userId))
                .orElseThrow(() -> (new ResponseStatusException(HttpStatus.NOT_FOUND)));

        var listaLivros = user.getEmprestimos().stream().map(emprestimo -> (new EmprestimosByUserIdDto(emprestimo.getBook().getBookId().toString(),
                                                                                                    emprestimo.getBook().getTitulo(),
                                                                                                    emprestimo.getBook().getAutor(),
                                                                                                    emprestimo.getBook().getAnoPubli(),
                                                                                                    emprestimo.getDataEmprestimo(),
                                                                                                    emprestimo.isDevolvido(),
                                                                                                    emprestimo.getDataDevolucao(),
                                                                                                    emprestimo.getEmprestimoId().toString()))).collect(Collectors.toList());
        return listaLivros;
    }

    private DadosGeraisDeEmprestimoDto getDadosGeraisEmprestimos(User user){
        Integer total = user.getEmprestimos().size();
        Integer devolvidos =  (int) user.getEmprestimos().stream().filter(em -> em.isDevolvido()).count();
        var ativos = total - devolvidos;

        return new DadosGeraisDeEmprestimoDto(total, devolvidos, ativos);
    }

    public List<EmprestimosItemListDto> listarTodosEmprestimos(){
        
        return emprestimoRepository.findAll().stream()
                        .map(dado -> (new EmprestimosItemListDto(  dado.getUser().getNome(),
                                                                    dado.getBook().getTitulo(),
                                                                    dado.isDevolvido(),
                                                                    dado.getDataEmprestimo(),
                                                                    dado.getDataDevolucao(),
                                                                    dado.getEmprestimoId().toString())))
                                                                .toList();
    }

    public void registrarAdmin(CreateAdmDto createAdmDto){
        var emailExist = userRepository.existsByEmail(createAdmDto.email());
        
        if(createAdmDto.nome() == null || createAdmDto.nome().isBlank()
        || createAdmDto.email() == null || createAdmDto.email().isBlank()
        || createAdmDto.password() == null || createAdmDto.password().isBlank()){
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_ENTITY, "Todos os campos precisam estar preenchidos");
        }
        
        User user = new User();
        user.setNome(createAdmDto.nome());
        user.setEmail(createAdmDto.email());
        user.setPassword(passwordEncoder.encode(createAdmDto.password()));
        var role = roleRepository.findByNome(Values.ADMIN.name());
        user.setRoles(Set.of(role));
        user.setCreationTimeStamp(Instant.now());

        userRepository.save(user);
    }

    public EmprestimoAllInfoDto verUnicoEmprestimo(String emprestimoId){
        var emprestimo = emprestimoRepository.findById(UUID.fromString(emprestimoId))
                            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        return new EmprestimoAllInfoDto(emprestimo.getUser().getNome(),
                                        emprestimo.getUser().getEmail(),
                                        emprestimo.getUser().getUserId().toString(),
                                        emprestimo.getBook().getTitulo(),
                                        emprestimo.getBook().getIsbn(),
                                        emprestimo.getBook().getBookId().toString(),
                                        emprestimo.isDevolvido(),
                                        emprestimo.getDataEmprestimo(),
                                        emprestimo.getDataDevolucao(),
                                        emprestimo.getEmprestimoId().toString());
    }

}
