package spring.security.babel.controler;

import java.util.List;

import org.apache.catalina.connector.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import spring.security.babel.controler.dtos.CreateBookDto;
import spring.security.babel.controler.dtos.EditBookRequestDto;
import spring.security.babel.controler.dtos.BookResponseDto;
import spring.security.babel.entity.BookListItemDto;
import spring.security.babel.service.BookService;




@RestController
@RequestMapping("/books")
public class BookController {
    private final BookService bookService;
    

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }


    @PostMapping()
    @PreAuthorize("hasAnyAuthority('SCOPE_ADMIN', 'SCOPE_SUPERVISOR')")
    public ResponseEntity<Void> criarLivro(@RequestBody CreateBookDto createBookDto) {
        bookService.criarLivro(createBookDto);
        
        return ResponseEntity.ok().build();
    }
    
    @GetMapping("/list")
    @PreAuthorize("hasAnyAuthority('SCOPE_ADMIN', 'SCOPE_SUPERVISOR')")
    public ResponseEntity<List<BookListItemDto>> listarLivros() {
        var lista = bookService.listarLivros();
        
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/{bookId}")
    @PreAuthorize("hasAnyAuthority('SCOPE_ADMIN', 'SCOPE_SUPERVISOR')")
    public ResponseEntity<BookResponseDto> getBookByIDd(@PathVariable("bookId") String bookId) {
        var book = bookService.verInfoLivro(bookId);

        return ResponseEntity.ok().body(book);
    }
    

    @DeleteMapping("/excluir/{bookId}")
    @PreAuthorize("hasAnyAuthority('SCOPE_ADMIN', 'SCOPE_SUPERVISOR')")
    public ResponseEntity<Void> excluirLivro(@PathVariable("bookId") String bookId){
        bookService.deleteBook(bookId);
        return ResponseEntity.ok().build();
    }

    @PutMapping("editar/{bookId}")
    @PreAuthorize("hasAnyAuthority('SCOPE_ADMIN', 'SCOPE_SUPERVISOR')")
    public ResponseEntity<Void> editarLivro(@PathVariable("bookId") String bookId, @RequestBody EditBookRequestDto edit) {
        bookService.editLivroById(bookId, edit);
        return ResponseEntity.ok().build();
    }
}
