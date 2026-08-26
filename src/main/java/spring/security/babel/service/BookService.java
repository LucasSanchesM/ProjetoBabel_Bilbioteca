package spring.security.babel.service;

import java.io.IOException;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import spring.security.babel.controler.dtos.BookResponseDto;
import spring.security.babel.controler.dtos.CreateBookDto;
import spring.security.babel.controler.dtos.EditBookRequestDto;
import spring.security.babel.entity.Book;
import spring.security.babel.entity.BookListItemDto;
import spring.security.babel.entity.Image;
import spring.security.babel.repository.BookRepository;
import spring.security.babel.repository.ImageRepository;

@Service
public class BookService {
    private final BookRepository bookRepository;
    private final ImageService imageService;
    private final ImageRepository imageRepository;
    private static final String URL_CAPA_PADRAO = "https://placehold.co/400x600?text=Sem+Capa";
    

    public BookService(BookRepository bookRepository, ImageService imageService, ImageRepository imageRepository) {
        this.bookRepository = bookRepository;
        this.imageService = imageService;
        this.imageRepository = imageRepository;
    }

    public void criarLivro(CreateBookDto createBookDto, MultipartFile file) throws IOException{
        var book = new Book();
        book.setTitulo(createBookDto.titulo());
        book.setAutor(createBookDto.autor());
        book.setAnoPubli(createBookDto.anoPubli());
        book.setEstoque(createBookDto.estoque());
        book.setObtencao(createBookDto.obtencao());
        book.setCreationTimeStamp(Instant.now());
        book.setIsbn(createBookDto.isbn());

        bookRepository.save(book);

        if(file!= null && !file.isEmpty()){
            imageService.uploadImage(file, book.getBookId().toString());
        }else{
            Image image = new Image(null, book.getBookId(), URL_CAPA_PADRAO, null);
            imageRepository.save(image);
        }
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

    public BookResponseDto verInfoLivro(String bookId){
        var book = bookRepository.findById(UUID.fromString(bookId))
                    .orElseThrow(() -> (new ResponseStatusException(HttpStatus.NOT_FOUND, "livro nao encontrado")));
        List<String> emprestantes = book.getEmprestimos().stream().map(p -> p.getUser().getNome()).toList();
        
        return new BookResponseDto(book.getIsbn(), book.getTitulo(), book.getAutor(), book.getAnoPubli(), book.getEstoque(), book.getObtencao(), book.getCreationTimeStamp(), emprestantes);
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
