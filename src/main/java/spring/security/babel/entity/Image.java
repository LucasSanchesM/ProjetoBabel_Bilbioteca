package spring.security.babel.entity;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Image {

    @Id
    @Column(name = "image_id")
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID imageId;

    @Column(name = "book_id", nullable = false)
    private UUID bookId;

    @Column(name = "image_url")
    private String imageUrl;

    @Column(name = "public_id")
    private String publicId;

    public Image() {
    }

    

    public Image(UUID imageId, UUID bookId, String imageUrl, String publicId) {
        this.imageId = imageId;
        this.bookId = bookId;
        this.imageUrl = imageUrl;
        this.publicId = publicId;
    }



    public UUID getImageId() {
        return imageId;
    }

    public void setImageId(UUID imageId) {
        this.imageId = imageId;
    }

    public UUID getBookId() {
        return bookId;
    }

    public void setBookId(UUID bookId) {
        this.bookId = bookId;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }



    public String getPublicId() {
        return publicId;
    }



    public void setPublicId(String publicId) {
        this.publicId = publicId;
    }

    

}
