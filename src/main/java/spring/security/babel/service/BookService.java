package spring.security.babel.service;

import java.time.Instant;
import java.util.List;

import org.springframework.stereotype.Service;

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
}
