package spring.security.babel.controler.dtos;

import java.time.Instant;

public record EmprestimosByUserIdDto(String bookId, String titulo, String autor, Integer anoPubli, Instant dataEmprestimo, boolean devolvido, Instant dataDevolucao, String emprestimoId) {

}
