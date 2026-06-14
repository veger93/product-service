package com.service.productservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CategoryRequest {

    @NotBlank(message = "Название категории не может быть пустым")
    @Size(min = 2, max = 100, message = "Название от 2 до 100 символов")
    private String name;

    @Size(max = 500, message = "Описание не более 500 символов")
    private String description;

    private String imageUrl;
}
