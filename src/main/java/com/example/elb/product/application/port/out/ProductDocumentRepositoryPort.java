package com.example.elb.product.application.port.out;

import com.example.elb.product.adapter.web.ProductSearchResponse;
import com.example.elb.product.domain.ProductDocument;

import java.util.List;

public interface ProductDocumentRepositoryPort {

    void save(ProductDocument product);
    void deleteById(String id);

    List<String> findSuggestions(String query, int size);
    List<ProductSearchResponse> searchProducts(String query, String category, double minPrice, double maxPrice, int page, int size);
}
