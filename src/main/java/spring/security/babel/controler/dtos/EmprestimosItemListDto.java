package spring.security.babel.controler.dtos;

import java.time.Instant;

public record EmprestimosItemListDto(String pessoa, String livro, boolean devolvido, Instant dataEmprestimo, Instant dataDevolucao, String emprestimoId) {

}
