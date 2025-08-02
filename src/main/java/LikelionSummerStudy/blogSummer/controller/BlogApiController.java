package LikelionSummerStudy.blogSummer.controller;

import LikelionSummerStudy.blogSummer.domain.Article;
import LikelionSummerStudy.blogSummer.dto.request.AddArticleRequest;
import LikelionSummerStudy.blogSummer.dto.request.UpdateArticleRequest;
import LikelionSummerStudy.blogSummer.dto.response.ArticleResponse;
import LikelionSummerStudy.blogSummer.service.BlogService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.security.Principal;
import java.util.List;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/articles")
public class BlogApiController {

    private final BlogService blogService;

    /**
     * 게시글 작성 - 이미지 포함 (multipart/form-data)
     */
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> addArticle(@ModelAttribute AddArticleRequest request,
                                        Principal principal) {
        try {
            if (principal == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("인증된 사용자만 글을 등록할 수 있습니다.");
            }

            String userName = principal.getName();
            log.info("Logged in user: {}", userName);

            // 요청 디버깅 로그
            log.info("제목: {}", request.getTitle());
            log.info("내용: {}", request.getContent());
            if (request.getImageFiles() != null) {
                log.info("이미지 개수: {}", request.getImageFiles().size());
                for (MultipartFile file : request.getImageFiles()) {
                    log.info("파일명: {}", file.getOriginalFilename());
                }
            }

            Article savedArticle = blogService.save(request, userName);
            return ResponseEntity.status(HttpStatus.CREATED).body(new ArticleResponse(savedArticle));
        } catch (Exception e) {
            log.error("게시글 등록 중 오류 발생", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("글 등록 중 오류가 발생했습니다: " + e.getMessage());
        }
    }


    /**
     * 게시글 전체 조회
     */
    @GetMapping
    public ResponseEntity<List<ArticleResponse>> findAllArticles() {
        List<Article> articles = blogService.findAll();
        List<ArticleResponse> articleResponse = articles.stream()
                .map(ArticleResponse::new)
                .toList();
        return ResponseEntity.ok().body(articleResponse);
    }

    /**
     * 게시글 단건 조회
     */
    @GetMapping("/{id}")
    public ResponseEntity<ArticleResponse> findArticle(@PathVariable("id") Long id) {
        Article article = blogService.findById(id);
        return ResponseEntity.ok().body(new ArticleResponse(article));
    }

    /**
     * 게시글 수정 - 이미지 포함 (multipart/form-data)
     */
    @PutMapping(value = "/{id}", consumes = "multipart/form-data")
    public ResponseEntity<ArticleResponse> updateArticle(@PathVariable("id") long id,
                                                         @ModelAttribute UpdateArticleRequest request) {
        Article updatedArticle = blogService.update(id, request);
        return ResponseEntity.ok().body(new ArticleResponse(updatedArticle));
    }

    /**
     * 게시글 부분 수정 (patch) - 이미지 포함 (선택적) (multipart/form-data)
     */
    @PatchMapping(value = "/{id}", consumes = "multipart/form-data")
    public ResponseEntity<ArticleResponse> patchArticle(@PathVariable("id") long id,
                                                        @ModelAttribute UpdateArticleRequest request) {
        Article updatedArticle = blogService.patch(id, request);
        return ResponseEntity.ok().body(new ArticleResponse(updatedArticle));
    }

    /**
     * 게시글 삭제
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteArticle(@PathVariable("id") Long id) {
        blogService.delete(id);
        return ResponseEntity.ok().build();
    }
}
