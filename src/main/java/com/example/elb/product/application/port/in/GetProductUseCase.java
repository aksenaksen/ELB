package com.example.elb.product.application.port.in;

import com.example.elb.product.adapter.web.ProductSearchResponse;
import com.example.elb.product.domain.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface GetProductUseCase {
    Optional<Product> getProduct(Long id);
    Page<Product> getAllProducts(Pageable pageable);
    List<String> getSuggestions(String query);

    List<ProductSearchResponse> searchProducts(String query, String category, double minPrice, double maxPrice, int page, int size);
}