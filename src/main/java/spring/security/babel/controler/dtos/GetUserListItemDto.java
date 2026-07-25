package spring.security.babel.controler.dtos;

import java.time.Instant;
import java.util.List;

public record GetUserListItemDto(String userId, String nome, String email, String password, List<EmprestimoReturnDto> emprestimoReturnDtos, Instant creationTimeStamp) {

}
