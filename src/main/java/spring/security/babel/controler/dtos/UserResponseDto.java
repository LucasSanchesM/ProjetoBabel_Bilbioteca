package spring.security.babel.controler.dtos;

import java.time.Instant;
import java.util.List;

public record UserResponseDto(String userId, String nome, String email, String password, DadosGeraisDeEmprestimoDto dadosEmprestimos, List<RoleReturnDto> roles, Instant creationTimeStamp) {

}
