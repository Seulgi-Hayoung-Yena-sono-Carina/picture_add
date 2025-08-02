package LikelionSummerStudy.blogSummer.dto.response;
import java.util.List;
import LikelionSummerStudy.blogSummer.domain.Article;
import lombok.Data;

@Data
public class ArticleListViewResponse {
    private final Long id;
    private final String title;
    private final String content;
    private final List<String> imageUrls;

    public ArticleListViewResponse(Article article) {
        this.id = article.getId();
        this.title = article.getTitle();
        this.content = article.getContent();
        this.imageUrls = article.getImageUrls(); // Article 엔티티에서 이미지 리스트를 가져온다고 가정
    }

    public List<String> getImageUrls() {
        return imageUrls;
    }
}

