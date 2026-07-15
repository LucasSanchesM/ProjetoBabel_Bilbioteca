package spring.security.babel.controler.dtos;

public record LoginResponseDto(String token, Long expiresIn) {

}
