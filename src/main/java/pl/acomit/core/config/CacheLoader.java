package pl.acomit.core.config;

import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@AllArgsConstructor
public class CacheLoader {
    /*private final FieldConfigVersionReadService fieldConfigVersionReadService;

    @PostConstruct
    public void preloadCache() {
        List<FieldConfigVersionDto> allConfigVersions = fieldConfigVersionReadService.findAll();
    }*/
}
