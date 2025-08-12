package com.example.elb.product.application.service;

import com.example.elb.product.adapter.web.ProductSearchResponse;
import com.example.elb.product.application.port.in.*;
import com.example.elb.product.application.port.out.ProductDocumentRepositoryPort;
import com.example.elb.product.application.port.out.ProductRepositoryPort;
import com.example.elb.product.domain.Product;
import com.example.elb.product.domain.ProductDocument;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductService implements CreateProductUseCase, GetProductUseCase, UpdateProductUseCase, DeleteProductUseCase {

    private final ProductRepositoryPort productRepositoryPort;
    private final ProductDocumentRepositoryPort productDocumentRepositoryPort;

    @Override
    public Product createProduct(CreateProductCommand command) {
        Product product = new Product(
                command.name(),
                command.description(),
                command.price(),
                command.rating(),
                command.category()
        );
        Product savedProduct =  productRepositoryPort.save(product);

        productDocumentRepositoryPort.save(ProductDocument.from(savedProduct));

        return savedProduct;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Product> getProduct(Long id) {
        return productRepositoryPort.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Product> getAllProducts(Pageable pageable) {
        return productRepositoryPort.findAll(pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public List<String> getSuggestions(String query) {
        return productDocumentRepositoryPort.findSuggestions(query, 5);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductSearchResponse> searchProducts(String query, String category, double minPrice, double maxPrice, int page, int size) {
        return productDocumentRepositoryPort.searchProducts(query, category, minPrice, maxPrice, page, size);
    }

    @Override
    public Product updateProduct(Long id, UpdateProductCommand command) {
        Product existingProduct = productRepositoryPort.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        
        Product updatedProduct = existingProduct.updateProduct(
                command.name(),
                command.description(),
                command.price(),
                command.rating(),
                command.category()
        );
        updatedProduct = productRepositoryPort.save(updatedProduct);

        productDocumentRepositoryPort.save(ProductDocument.from(updatedProduct));
        return updatedProduct;
    }

    @Override
    public void deleteProduct(Long id) {
        productRepositoryPort.deleteById(id);
        productDocumentRepositoryPort.deleteById(id.toString());
    }
}