package spring.security.babel.controler.dtos;

import java.time.Instant;

public record EmprestimoReturnDto(String bookId, String titulo, String autor, Integer anoPubli, Instant dataEmprestimo) {

}
