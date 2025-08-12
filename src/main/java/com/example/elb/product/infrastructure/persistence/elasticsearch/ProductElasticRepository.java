package com.example.elb.product.infrastructure.persistence.elasticsearch;

import com.example.elb.product.domain.ProductDocument;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

public interface ProductElasticRepository extends ElasticsearchRepository<ProductDocument, String> {
}
