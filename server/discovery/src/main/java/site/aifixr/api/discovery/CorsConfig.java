package site.aifixr.api.discovery;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.reactive.CorsWebFilter;
import org.springframework.web.cors.reactive.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
public class CorsConfig {

    @Bean
    public CorsWebFilter corsWebFilter() {
        CorsConfiguration corsConfig = new CorsConfiguration();

        // 허용할 오리진 설정
        corsConfig.setAllowedOriginPatterns(List.of("*")); // 모든 오리진 허용

        // 허용할 HTTP 메서드
        corsConfig.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS"));

        // 허용할 헤더
        corsConfig.setAllowedHeaders(List.of("*"));

        // 인증 정보 허용
        corsConfig.setAllowCredentials(true);

        // preflight 요청 캐시 시간
        corsConfig.setMaxAge(3600L);

        // 노출할 헤더
        corsConfig.setExposedHeaders(List.of("Authorization", "Content-Type"));

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", corsConfig);

        return new CorsWebFilter(source);
    }
}
