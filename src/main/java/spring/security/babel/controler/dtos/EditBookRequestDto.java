package spring.security.babel.controler.dtos;

import java.util.Date;

public record EditBookRequestDto(String isbn, String titulo, String autor, Integer anoPubli, Integer estoque, Date obtencao) {

}
