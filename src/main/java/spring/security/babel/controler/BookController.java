package spring.security.babel.controler;

import org.springframework.web.bind.annotation.RestController;

import spring.security.babel.controler.dtos.CreateBookDto;
import spring.security.babel.entity.Book;
import spring.security.babel.service.BookService;
import spring.security.babel.service.UserService;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;


@RestController
@RequestMapping("/books")
public class BookController {
    private final BookService bookService;
    

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }


    @PostMapping()
    @PreAuthorize("hasAnyAuthority('SCOPE_ADMIN', 'SCOPE_BASIC')")
    public ResponseEntity<Void> criarLivro(@RequestBody CreateBookDto createBookDto) {
        bookService.criarLivro(createBookDto);
        
        return ResponseEntity.ok().build();
    }
    
    @GetMapping("/list")
    @PreAuthorize("hasAnyAuthority('SCOPE_ADMIN', 'SCOPE_BASIC')")
    public ResponseEntity<List<Book>> listarLivros() {
        var lista = bookService.listarLivros();
        
        return ResponseEntity.ok(lista);
    }
}
