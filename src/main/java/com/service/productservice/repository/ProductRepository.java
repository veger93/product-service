package com.service.productservice.repository;

import com.service.productservice.dto.ProductRequest;
import com.service.productservice.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Все товары определённой категории
    List<Product> findByCategoryId(Long categoryId);

    // Все доступные товары (available = true)
    List<Product> findByAvailableTrue();

    // Поиск по названию — ILIKE означает поиск без учёта регистра
    // %name% означает что искомое слово может быть в любом месте строки
    @Query("SELECT p FROM Product p WHERE LOWER(p.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Product> findByNameContainingIgnoreCase(String name);

    // Доступные товары определённой категории
    List<Product> findByCategoryIdAndAvailableTrue(Long categoryId);
}
