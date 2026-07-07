package spring.security.babel.service;

import java.time.Instant;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import spring.security.babel.controler.dtos.CreateUserDto;
import spring.security.babel.entity.User;
import spring.security.babel.repository.UserRepository;

@Service
public class UserService {


    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    

    public UserService(UserRepository userRepository, BCryptPasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }



    public void criarUsuario(CreateUserDto createUserDto){
        var emailExist = userRepository.existsByEmail(createUserDto.email());
        if(emailExist){
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }
        var user = new User();
        user.setNome(createUserDto.nome());
        user.setEmail(createUserDto.email());
        user.setPassword(passwordEncoder.encode(createUserDto.password()));
        user.setCreationTimeStamp(Instant.now());

        userRepository.save(user);
    }

}
