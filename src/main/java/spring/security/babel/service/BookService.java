package spring.security.babel.service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import spring.security.babel.controler.dtos.CreateBookDto;
import spring.security.babel.controler.dtos.EditBookRequestDto;
import spring.security.babel.controler.dtos.GetBookResponseDto;
import spring.security.babel.entity.Book;
import spring.security.babel.entity.BookListItemDto;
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
        book.setIsbn(createBookDto.isbn());

        bookRepository.save(book);
    }

    public List<BookListItemDto> listarLivros(){
        return bookRepository.findAll().stream()
        .map(book -> new BookListItemDto(
            book.getBookId().toString(),
            book.getIsbn(),
            book.getTitulo(),
            book.getAutor(),
            book.getAnoPubli(),
            book.getEstoque(),
            book.getObtencao()
        ))
        .toList();
    }

    public void deleteBook(String bookId){
        var book = bookRepository.findById(UUID.fromString(bookId))
                    .orElseThrow(() -> (new ResponseStatusException(HttpStatus.NOT_FOUND)));

        bookRepository.deleteById(UUID.fromString(bookId));
    }

    public GetBookResponseDto verInfoLivro(String bookId){
        var book = bookRepository.findById(UUID.fromString(bookId))
                    .orElseThrow(() -> (new ResponseStatusException(HttpStatus.NOT_FOUND, "livro nao encontrado")));
        List<String> emprestantes = book.getEmprestimos().stream().map(p -> p.getUser().getNome()).toList();
        
        return new GetBookResponseDto(book.getIsbn(), book.getTitulo(), book.getAutor(), book.getAnoPubli(), book.getEstoque(), book.getObtencao(), book.getCreationTimeStamp(), emprestantes);
    }

    public void editLivroById(String bookId, EditBookRequestDto editInfos){
        var book = bookRepository.findById(UUID.fromString(bookId))
                    .orElseThrow(() -> (new ResponseStatusException(HttpStatus.NOT_FOUND, "livro nao encontrado")));

        if(editInfos.isbn() != null && !editInfos.isbn().isBlank()){
            book.setIsbn(editInfos.isbn());
        }
        if(editInfos.titulo() != null && !editInfos.titulo().isBlank()){
            book.setTitulo(editInfos.titulo());
        }
        if(editInfos.autor() != null && !editInfos.autor().isBlank()){
            book.setAutor(editInfos.autor());
        }
        if(editInfos.anoPubli() != null){
            book.setAnoPubli(editInfos.anoPubli());
        }
        if(editInfos.estoque() != null){
            book.setEstoque(editInfos.estoque());
        }
        if(editInfos.obtencao() != null){
            book.setObtencao(editInfos.obtencao());
        }

        bookRepository.save(book);
    }
}
