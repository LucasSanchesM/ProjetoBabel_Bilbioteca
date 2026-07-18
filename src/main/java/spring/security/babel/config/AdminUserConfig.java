package spring.security.babel.config;

import java.util.Set;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import spring.security.babel.entity.Role;
import spring.security.babel.entity.User;
import spring.security.babel.repository.RoleRepository;
import spring.security.babel.repository.UserRepository;

@Configuration
public class AdminUserConfig implements CommandLineRunner{
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    

    public AdminUserConfig(UserRepository userRepository, RoleRepository roleRepository,
            BCryptPasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }



    @Override
    public void run(String... args) throws Exception {
        var roleAdmin = roleRepository.findByNome(Role.Values.ADMIN.name());
        var userAdmin = userRepository.findByEmail("Admin@teste.com");
        userAdmin.ifPresentOrElse(
            
            user -> {
                    System.out.println("Usuario admin ja cadastrado");
                },
            () -> { var user = new User();
                    user.setEmail("Admin@teste.com");
                    user.setNome("Admin");
                    user.setPassword(passwordEncoder.encode("1234"));
                    user.setRoles(Set.of(roleAdmin));
                    userRepository.save(user);
                }
        );
    }
}
