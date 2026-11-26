package cn.sh.lz.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**").allowCredentials(true).allowedHeaders("*").allowedMethods("GET", "POST", "DELETE", "PATCH", "OPTIONS").allowedOriginPatterns(
            // https
            "https://localhost:[*]", "https://linkzhang.duckdns.org:[*]", "https://ipv4-link.duckdns.org:[*]", "https://ipv6-link.duckdns.org:[*]", "https://127.0.0.1:[*]", "https://10.0.0.254:[*]", "https://172.31.0.1:[*]", "https://172.31.0.5:[*]", "https://[::1]:[*]", "https://[fd00:ac1f:dc::1]:[*]", "https://[fd00:ac1f:dc::5]:[*]",

            // http
            "http://localhost:[*]", "http://linkzhang.duckdns.org:[*]", "http://ipv4-link.duckdns.org:[*]", "http://ipv6-link.duckdns.org:[*]", "http://127.0.0.1:[*]", "http://10.0.0.254:[*]", "http://172.31.0.1:[*]", "http://172.31.0.5:[*]", "http://[::1]:[*]", "http://[fd00:ac1f:dc::1]:[*]", "http://[fd00:ac1f:dc::5]:[*]").exposedHeaders("Authorization", "Content-Disposition").maxAge(3600);
    }
}
