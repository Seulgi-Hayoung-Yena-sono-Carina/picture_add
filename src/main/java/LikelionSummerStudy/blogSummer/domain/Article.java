package LikelionSummerStudy.blogSummer.domain;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@EntityListeners(AuditingEntityListener.class)
@Entity
@Data
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
public class Article {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id", updatable = false)
    private Long id;

    @Column(name="title", nullable = false)
    private String title;

    @Column(name="content", nullable = false)
    private String content;

    @Column(name="author", nullable = false)
    private String author;

    @ElementCollection
    @CollectionTable(name = "article_images", joinColumns = @JoinColumn(name = "article_id"))
    @Column(name = "image_url")
    private List<String> imageUrls; // null 허용

    @CreatedDate
    @Column(name="created_at", updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name="updated_at")
    private LocalDateTime updatedAt;

    public Article(String title, String content, String author) {
        this.title = title;
        this.content = content;
        this.author = author;
        // imageUrls는 null 그대로 (생략 가능)
    }

    @Builder
    public Article(String title, String content, String author, List<String> imageUrls) {
        this.title = title;
        this.content = content;
        this.author = author;
        this.imageUrls = imageUrls != null ? imageUrls : new ArrayList<>();
    }

    public void update(String title, String content, List<String> imageUrls) {
        this.title = title;
        this.content = content;
        if (imageUrls != null) {
            this.imageUrls = imageUrls;
        }
    }

    public void update(Optional<String> title, Optional<String> content, Optional<List<String>> imageUrls) {
        title.ifPresent(t -> this.title = t);
        content.ifPresent(c -> this.content = c);
        imageUrls.ifPresent(imgs -> this.imageUrls = imgs);
    }

    public List<String> getSafeImageUrls() {
        return imageUrls != null ? imageUrls : List.of(); // 사용 시 안전하게 반환
    }
}

