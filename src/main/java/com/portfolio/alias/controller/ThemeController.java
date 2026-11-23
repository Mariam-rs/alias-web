package com.portfolio.alias.controller;
import com.portfolio.alias.model.Theme;
import com.portfolio.alias.service.ThemeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
@RestController
@RequestMapping("/api/themes")
public class ThemeController {
    private final ThemeService themeService;
    public ThemeController(ThemeService themeService) {
        this.themeService = themeService;
    }
    @GetMapping
    public List<Theme> getThemes() {
        return themeService.getSystemThemes();
    }
}