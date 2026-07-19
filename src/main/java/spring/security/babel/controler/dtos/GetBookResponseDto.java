package spring.security.babel.controler.dtos;

import java.time.Instant;
import java.util.Date;
import java.util.List;

public record GetBookResponseDto(String isbn, String titulo, String autor, Integer anoPubli, Integer estoque, Date obtencao, Instant creationTimeStamp, List<String> emprestantes) {

}
