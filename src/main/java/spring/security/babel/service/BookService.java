package spring.security.babel.service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import spring.security.babel.controler.dtos.CreateBookDto;
import spring.security.babel.entity.Book;
import spring.security.babel.repository.BookRepository;

@Service
public class BookService {
    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public void criarLivro(CreateBookDto createBookDto){
        var book = new Book();
        book.setTitulo(createBookDto.titulo());
        book.setAutor(createBookDto.autor());
        book.setAnoPubli(createBookDto.anoPubli());
        book.setEstoque(createBookDto.estoque());
        book.setObtencao(createBookDto.obtencao());
        book.setCreationTimeStamp(Instant.now());

        bookRepository.save(book);
    }

    public List<Book> listarLivros(){
        return bookRepository.findAll();
    }

    public void deleteBook(String bookId){
        var book = bookRepository.findById(UUID.fromString(bookId))
                    .orElseThrow(() -> (new ResponseStatusException(HttpStatus.NOT_FOUND)));

        bookRepository.deleteById(UUID.fromString(bookId));
    }
}
