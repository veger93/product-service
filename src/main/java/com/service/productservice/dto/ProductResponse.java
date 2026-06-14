package com.service.productservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.aspectj.apache.bcel.classfile.LineNumber;

import java.math.BigDecimal;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProductResponse {

    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private Integer stock;
    private String imageUrl;
    private String unit;
    private Boolean available;

    // Вместо всего объекта Category возвращаем только нужные поля
    // Если вернуть Category целиком — там будет список всех товаров
    // категории, что создаст рекурсию и огромный JSON
    private Long categoryId;
    private String categoryName;
}
