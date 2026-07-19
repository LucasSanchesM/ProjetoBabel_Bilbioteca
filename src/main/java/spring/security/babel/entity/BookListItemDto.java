package spring.security.babel.entity;

import java.util.Date;

public record BookListItemDto(String bookId, String isbn, String titulo, String autor, Integer anoPubli, Integer estoque, Date obtencao) {
}
