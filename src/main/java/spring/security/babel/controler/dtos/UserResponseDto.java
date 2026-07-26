package spring.security.babel.controler.dtos;

import java.time.Instant;
import java.util.List;

public record UserResponseDto(String userId, String nome, String email, String password, List<EmprestimosByUserIdDto> emprestimoReturnDtos, List<RoleReturnDto> roles, Instant creationTimeStamp) {

}
