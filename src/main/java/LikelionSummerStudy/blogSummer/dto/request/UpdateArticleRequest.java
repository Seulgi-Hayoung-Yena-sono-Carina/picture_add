package LikelionSummerStudy.blogSummer.dto.request;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;
import org.springframework.web.multipart.MultipartFile;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class UpdateArticleRequest {
    private String title;
    private String content;
    private List<MultipartFile> imageFiles; // ✅ 이걸 추가해야 blogService에서 오류 안 남
}
