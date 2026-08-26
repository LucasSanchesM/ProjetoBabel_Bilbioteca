package spring.security.babel.controler;

import java.io.IOException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import spring.security.babel.controler.dtos.GetUrlImageResponse;
import spring.security.babel.service.ImageService;



@RestController
@RequestMapping("images/")
public class ImageController {

    private ImageService imageService;

    public ImageController(ImageService imageService) {
        this.imageService = imageService;
    }


    @PostMapping("/{bookId}")
    @PreAuthorize("hasAnyAuthority('SCOPE_ADMIN', 'SCOPE_SUPERVISOR')")
    public ResponseEntity<Void> guardarImagem(@RequestParam("file") MultipartFile file, @PathVariable("bookId") String bookId) {
        try{
            imageService.uploadImage(file, bookId);
        }catch(IOException e){
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT, "erro, imagem nao enviada");
        }

        
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{bookId}")
    @PreAuthorize("hasAnyAuthority('SCOPE_ADMIN', 'SCOPE_SUPERVISOR', 'SCOPE_BASIC')")
    public ResponseEntity<GetUrlImageResponse> pegarUrlImagem(@PathVariable String bookId) {
        var urlImage = imageService.getUrlImage(bookId);
        return ResponseEntity.ok(urlImage);
    }
    
    


}
