package LikelionSummerStudy.blogSummer.dto.response;

import LikelionSummerStudy.blogSummer.domain.Article;
import lombok.Data;

import java.util.List;

@Data
public class ArticleResponse {
    private final String title;
    private final String content;
    private final List<String> imageUrls;

    public ArticleResponse(Article article) {
        this.title = article.getTitle();
        this.content = article.getContent();
        this.imageUrls = article.getSafeImageUrls(); // null 방지용
    }
}
