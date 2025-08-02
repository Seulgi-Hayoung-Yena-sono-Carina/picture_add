package LikelionSummerStudy.blogSummer.service;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Component
public class S3Uploader {

    // 실제 파일 시스템 경로 (프로젝트 루트 기준, 실행 시 항상 존재하는 곳)
    private final String uploadDir = System.getProperty("user.dir") + "/uploads";
    private final String baseUrl = "/images";  // 정적 리소스 서빙 경로

    public String upload(MultipartFile file) {
        try {
            // 디렉토리 생성
            File directory = new File(uploadDir);
            if (!directory.exists()) {
                directory.mkdirs();
            }

            // 파일 이름 중복 방지
            String fakeFileName = UUID.randomUUID() + "-" + file.getOriginalFilename();

            // 저장 경로
            File targetFile = new File(directory, fakeFileName);
            file.transferTo(targetFile);

            // 💡 실제로는 "/images/**" 요청을 uploadDir 경로와 매핑해야 함 (정적 리소스 설정 필요)
            return baseUrl + "/" + fakeFileName;

        } catch (IOException e) {
            throw new RuntimeException("이미지 업로드 실패", e);
        }
    }
}

