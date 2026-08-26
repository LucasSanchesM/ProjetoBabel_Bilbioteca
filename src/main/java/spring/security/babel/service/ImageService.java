package spring.security.babel.service;

import java.io.IOException;
import java.util.Map;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;

import spring.security.babel.controler.dtos.GetUrlImageResponse;
import spring.security.babel.entity.Image;
import spring.security.babel.repository.ImageRepository;

@Service
public class ImageService {

    private Cloudinary cloudinary;
    private ImageRepository imageRepository;

    public ImageService(Cloudinary cloudinary, ImageRepository imageRepository) {
        this.cloudinary = cloudinary;
        this.imageRepository = imageRepository;
    }

    public void uploadImage(MultipartFile file, String bookId) throws IOException{

        Map uploadResult = cloudinary.uploader().upload(file.getBytes(), ObjectUtils.asMap("folder",
                                                                                                    "livros",
                                                                                                    "resource_type",
                                                                                                    "auto"));
        String imageUrl = uploadResult.get("secure_url").toString();
        String publicId = uploadResult.get("public_id").toString();

        Image image = new Image(null, UUID.fromString(bookId), imageUrl, publicId);

        imageRepository.save(image);
    }

    public GetUrlImageResponse getUrlImage(String bookId){
        Image image =  imageRepository.findByBookId(UUID.fromString(bookId))
                                        .orElseThrow(() -> new RuntimeException("Imagem não encontrada para o livro informado"));
        return new GetUrlImageResponse(image.getImageUrl());
    }

}
