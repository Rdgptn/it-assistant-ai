package com.itassistant.controller;

import com.itassistant.dto.CategoryResponse;
import com.itassistant.repository.CategoryRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryRepository categories;

    /** Consulta simples, sem regra de negócio. */
    public CategoryController(CategoryRepository categories) {
        this.categories = categories;
    }

    /** Lista as categorias de chamado. */
    @GetMapping
    public List<CategoryResponse> list() {
        return categories.findAll().stream()
                .map(c -> new CategoryResponse(c.getId(), c.getName()))
                .toList();
    }
}
