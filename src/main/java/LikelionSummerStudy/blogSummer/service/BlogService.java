package LikelionSummerStudy.blogSummer.service;
import LikelionSummerStudy.blogSummer.domain.Article;
import LikelionSummerStudy.blogSummer.dto.request.AddArticleRequest;
import LikelionSummerStudy.blogSummer.dto.request.UpdateArticleRequest;
import LikelionSummerStudy.blogSummer.dto.response.ArticleResponse;
import LikelionSummerStudy.blogSummer.repository.BlogRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class BlogService {
    private final BlogRepository blogRepository;
    private final S3Uploader s3Uploader; // 이미지 업로더 의존성 추가

    public Article save(AddArticleRequest request, String userName) {
        List<MultipartFile> imageFiles = request.getImageFiles();
        List<String> imageUrls = new ArrayList<>();

        if (imageFiles != null && !imageFiles.isEmpty()) {
            for (MultipartFile file : imageFiles) {
                String imageUrl = s3Uploader.upload(file);
                imageUrls.add(imageUrl);
            }
        }

        return blogRepository.save(request.toEntity(userName, imageUrls));
    }


    public List<Article> findAll() {
        return blogRepository.findAll();
    }

    public Article findById(long id) {
        return blogRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("not found: " + id));
    }

    public void delete(Long id) {
        Article article = blogRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("not found : " + id));
        authorizeArticleAuthor(article);
        blogRepository.delete(article);
    }

    @Transactional
    public Article update(long id, UpdateArticleRequest request) {
        Article article = blogRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("not found: " + id));
        authorizeArticleAuthor(article);

        List<String> imageUrls = extractImageUrls(request.getImageFiles());
        article.update(request.getTitle(), request.getContent(), imageUrls); // 이미지 포함 update
        return article;
    }

    @Transactional
    public Article patch(long id, UpdateArticleRequest request) {
        Article article = blogRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("not found: " + id));
        authorizeArticleAuthor(article);

        Optional<List<String>> imageUrls = Optional.ofNullable(extractImageUrls(request.getImageFiles()));
        article.update(
                Optional.ofNullable(request.getTitle()),
                Optional.ofNullable(request.getContent()),
                imageUrls
        );
        return article;
    }

    private static void authorizeArticleAuthor(Article article) {
        String userName = SecurityContextHolder.getContext().getAuthentication().getName();
        if (!article.getAuthor().equals(userName)) {
            throw new IllegalArgumentException("not authorized");
        }
    }

    // 🔽 이미지 파일 → URL 리스트 변환
    private List<String> extractImageUrls(List<MultipartFile> imageFiles) {
        if (imageFiles == null || imageFiles.isEmpty()) return List.of();

        return imageFiles.stream()
                .filter(file -> !file.isEmpty())
                .map(s3Uploader::upload)
                .toList();
    }
}
