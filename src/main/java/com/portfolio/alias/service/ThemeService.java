package com.portfolio.alias.service;
import com.portfolio.alias.model.Theme;
import org.springframework.stereotype.Service;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
@Service
public class ThemeService {
    // Сюда добавляются новые .txt словари одной строчкой:
    private static final Map<String, String> SYSTEM_THEMES = new LinkedHashMap<>();
    static {
        SYSTEM_THEMES.put("Стандартная игра", "alias_words_hard.txt");
        // Пример добавления новой темы:
        // SYSTEM_THEMES.put("Кино и сериалы", "movies.txt");
    }
    private final List<Theme> systemThemes = new ArrayList<>();
    public ThemeService() {
        long id = 1;
        for (Map.Entry<String, String> entry : SYSTEM_THEMES.entrySet()) {
            List<String> words = loadWords("/words/" + entry.getValue());
            if (!words.isEmpty()) {
                systemThemes.add(new Theme(id++, entry.getKey(), true, words));
            }
        }
    }
    public List<Theme> getSystemThemes() {
        return systemThemes;
    }
    private List<String> loadWords(String resourcePath) {
        try (InputStream is = getClass().getResourceAsStream(resourcePath)) {
            if (is == null) {
                throw new IllegalStateException("Файл словаря не найден: " + resourcePath);
            }
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(is,
                    StandardCharsets.UTF_8))) {
                return reader.lines()
                        .map(String::trim)
                        .filter(line -> !line.isEmpty())
                        .distinct()
                        .collect(Collectors.toList());
            }
        } catch (Exception e) {
            throw new RuntimeException("Ошибка чтения словаря " + resourcePath, e);
        }
    }
}
