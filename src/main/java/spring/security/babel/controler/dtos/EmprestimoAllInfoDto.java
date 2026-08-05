package spring.security.babel.controler.dtos;

import java.time.Instant;

public record EmprestimoAllInfoDto(String pessoa, String email, String pessoaId,  String livro, String isbn, String livroId, boolean devolvido, Instant dataEmprestimo, Instant dataDevolucao, String emprestimoId) {

}
