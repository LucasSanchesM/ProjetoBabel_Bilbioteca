package spring.security.babel.controler.dtos;

public record LoginResponse(String token, Long expiresIn) {

}
