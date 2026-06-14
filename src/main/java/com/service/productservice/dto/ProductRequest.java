package com.service.productservice.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductRequest {

    @NotBlank(message = "Название товара не может быть пустым")
    @Size(min = 2, max = 200, message = "Название от 2 до 200 символов")
    private String name;

    @Size(max = 1000, message = "Описание не более 1000 символов")
    private String description;

    @NotNull(message = "Цена обязательна")
    @DecimalMin(value = "0.01", message = "Цена должна быть больше нуля")
    private BigDecimal price;

    @NotNull(message = "Остаток на складе обязателен")
    @Min(value = 0, message = "Остаток не может быть отрицательным")
    private Integer stock;

    private String imageUrl;

    @NotBlank(message = "Единица измерения обязательна")
    private String unit;

    @NotNull(message = "ID категории обязателен")
    private Long categoryId;

}
