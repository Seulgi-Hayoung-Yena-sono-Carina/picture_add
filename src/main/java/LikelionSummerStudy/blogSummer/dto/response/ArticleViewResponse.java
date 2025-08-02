package LikelionSummerStudy.blogSummer.dto.response;

import LikelionSummerStudy.blogSummer.domain.Article;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.time.LocalDateTime;

@NoArgsConstructor
@Data
public class ArticleViewResponse {
    private Long id;
    private String title;
    private String content;
    private LocalDateTime createdAt;
    private String author;
    private List<String> imageUrls;

    public ArticleViewResponse(Article article) {
        this.id = article.getId();
        this.title = article.getTitle();
        this.content = article.getContent();
        this.createdAt = article.getCreatedAt();
        this.author = article.getAuthor();
        this.imageUrls = article.getImageUrls();
    }

    public ArticleViewResponse(Long id, String title, String content, LocalDateTime createdAt, String author, List<String> imageUrls) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.createdAt = createdAt;
        this.author = author;
        this.imageUrls = imageUrls;
    }
}
