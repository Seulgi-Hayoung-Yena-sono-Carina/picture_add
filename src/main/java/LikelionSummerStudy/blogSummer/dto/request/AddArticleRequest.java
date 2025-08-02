package LikelionSummerStudy.blogSummer.dto.request;

import LikelionSummerStudy.blogSummer.domain.Article;
import lombok.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class AddArticleRequest {
    private String title;
    private String content;

    // 이미지 파일은 multipart/form-data에서 따로 받음
    private List<MultipartFile> imageFiles;

    // imageUrls는 controller에서 S3 업로드 후 넘겨줘야 함
    public Article toEntity(String author, List<String> imageUrls) {
        return Article.builder()
                .title(title)
                .content(content)
                .author(author)
                .imageUrls(imageUrls)
                .build();
    }
}

