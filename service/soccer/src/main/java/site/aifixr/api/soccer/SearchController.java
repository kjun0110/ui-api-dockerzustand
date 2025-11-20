package site.aifixr.api.soccer;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;
import site.aifixr.api.soccer.common.Messenger;

@Slf4j
@RestController
public class SearchController {

    @GetMapping("/search")
    public Messenger search(@RequestParam String keyword) {
        // System.out으로 터미널에 출력
        System.out.println("========================================");
        System.out.println("🔍 프론트엔드에서 검색 요청 받음");
        System.out.println("입력된 키워드: " + keyword);
        System.out.println("========================================");

        log.info("========================================");
        log.info("🔍 검색 요청 받음");
        log.info("키워드: {}", keyword);
        log.info("========================================");

        // 키워드로 선수 검색
        // Discovery Server에서 /soccer/search로 요청이 오면
        // StripPrefix=1로 인해 /search로 변환되어 이 엔드포인트로 전달됨
        Messenger result = Messenger.builder()
                .code(200)
                .message("선수 검색 성공: " + keyword)
                .build();

        System.out.println("✅ 응답 반환: " + result.getMessage());
        log.info("✅ 응답 반환: {}", result.getMessage());
        return result;
    }
}
