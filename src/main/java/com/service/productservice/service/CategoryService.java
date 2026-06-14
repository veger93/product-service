package com.service.productservice.service;

import com.service.productservice.dto.CategoryRequest;
import com.service.productservice.dto.CategoryResponse;
import com.service.productservice.entity.Category;
import com.service.productservice.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    // Получить все категории
    public List<CategoryResponse> getAllCategories() {
        return categoryRepository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // Получить категорию по ID
    public CategoryResponse getCategoryById(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Катея не найдена с id: " + id));
        return toResponse(category);
    }

    // Создать новую категорию
    public CategoryResponse createCategory(CategoryRequest request) {
        if (categoryRepository.existsByName(request.getName())) {
            throw new RuntimeException("Категория с таким именем уже существует");
        }

        Category category = Category.builder()
                .name(request.getName())
                .description(request.getDescription())
                .imageUrl(request.getImageUrl())
                .build();

        return toResponse(categoryRepository.save(category));
    }

    // Обновить категорию
    public  CategoryResponse updateCategory(Long id, CategoryRequest request) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Категория не найдена с id: " + id));

        // Проверяем что новое название не занято другой категорией
        if (!category.getName().equals(request.getName()) && categoryRepository.existsByName(request.getName())) {
            throw new RuntimeException("Категория с таким названием уже существует");
        }

        category.setName(request.getName());
        category.setDescription(request.getDescription());
        category.setImageUrl(request.getImageUrl());

        return toResponse(categoryRepository.save(category));
    }

    // Удалить категорию
    public void deleteCategory(Long id) {
        if (!categoryRepository.existsById(id)) {
            throw new RuntimeException("Категория не найдена с id: " + id);
        }
        categoryRepository.deleteById(id);
    }


    // Приватный метод маппинга Entity → DTO
    // Выносим в отдельный метод чтобы не дублировать код
    private CategoryResponse toResponse(Category category) {
        return CategoryResponse.builder()
                .id(category.getId())
                .name(category.getName())
                .description(category.getDescription())
                .imageUrl(category.getImageUrl())
        // products может быть null если список ещё не инициализирован
                .productCount(category.getProducts() != null ? category.getProducts().size() : 0)
                .build();
    }
}
