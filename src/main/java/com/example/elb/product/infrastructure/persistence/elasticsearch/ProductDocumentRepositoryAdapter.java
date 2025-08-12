package com.example.elb.product.infrastructure.persistence.elasticsearch;

import co.elastic.clients.elasticsearch._types.query_dsl.*;
import com.example.elb.product.adapter.web.ProductSearchResponse;
import com.example.elb.product.application.port.out.ProductDocumentRepositoryPort;
import com.example.elb.product.domain.ProductDocument;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.elasticsearch.client.elc.NativeQuery;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.SearchHits;
import org.springframework.data.elasticsearch.core.query.HighlightQuery;
import org.springframework.data.elasticsearch.core.query.highlight.Highlight;
import org.springframework.data.elasticsearch.core.query.highlight.HighlightField;
import org.springframework.data.elasticsearch.core.query.highlight.HighlightParameters;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class ProductDocumentRepositoryAdapter implements ProductDocumentRepositoryPort {

    private final ProductElasticRepository productElasticRepository;
    private final ElasticsearchOperations elasticsearchOperations;

    @Override
    public void save(ProductDocument product) {
        productElasticRepository.save(product);
    }

    @Override
    public void deleteById(String id) {
        productElasticRepository.deleteById(id);
    }

    @Override
    public List<String> findSuggestions(String query, int size) {
        Query multiMatchQuery = buildAutoCompleteQuery(query);
        NativeQuery nativeQuery = NativeQuery.builder()
                .withQuery(multiMatchQuery)
                .withPageable(PageRequest.of(0, size))
                .build();

        SearchHits<ProductDocument> searchHits = elasticsearchOperations.search(nativeQuery, ProductDocument.class);
        return searchHits.getSearchHits().stream()
                .map(hit -> hit.getContent().getName())
                .toList();
    }

    @Override
    public List<ProductSearchResponse> searchProducts(String query, String category, double minPrice, double maxPrice, int page, int size) {
        Query boolQuery = buildSearchQuery(query, category, minPrice, maxPrice);
        HighlightQuery highlightQuery = buildHighlightQuery();
        
        NativeQuery nativeQuery = NativeQuery.builder()
                .withQuery(boolQuery)
                .withHighlightQuery(highlightQuery)
                .withPageable(PageRequest.of(page - 1, size))
                .build();

        SearchHits<ProductDocument> searchHits = elasticsearchOperations.search(nativeQuery, ProductDocument.class);
        return processSearchResults(searchHits);
    }

    private Query buildAutoCompleteQuery(String query) {
        return MultiMatchQuery.of(match ->
                match
                        .query(query)
                        .type(TextQueryType.BoolPrefix)
                        .fields("name.auto_complete", "name.auto_complete._2gram", "name.auto_complete._3gram")
        )._toQuery();
    }

    private Query buildSearchQuery(String query, String category, double minPrice, double maxPrice) {
        Query multiMatchQuery = MultiMatchQuery.of(match ->
                match
                        .query(query)
                        .fields("name^3", "description^3", "category^2")
                        .fuzziness("AUTO"))
                ._toQuery();
        List<Query> filters = new ArrayList<>();
        if (category != null&& !category.isEmpty()) {
            Query categoryFilter = TermQuery.of(term ->
                    term
                            .field("category.raw")
                            .value(category)
            )._toQuery();
            filters.add(categoryFilter);
        }

        Query priceRangeFilter = NumberRangeQuery.of(range ->
                range
                        .field("price")
                        .gte(minPrice)
                        .lte(maxPrice)
        )._toRangeQuery()._toQuery();
        filters.add(priceRangeFilter);

        Query ratingBoost = NumberRangeQuery.of(range ->
                range
                        .field("rating")
                        .gt(4.0)
        )._toRangeQuery()._toQuery();

        return BoolQuery.of(bool ->
                bool
                        .must(multiMatchQuery)
                        .filter(filters)
                        .should(ratingBoost)
        )._toQuery();
    }

    private HighlightQuery buildHighlightQuery() {
        HighlightParameters highlightParameters = HighlightParameters.builder()
                .withPreTags("<b>")
                .withPostTags("</b>")
                .build();

        Highlight highlight = new Highlight(highlightParameters, List.of(new HighlightField("name")));
        return new HighlightQuery(highlight, ProductDocument.class);
    }

    private List<ProductSearchResponse> processSearchResults(SearchHits<ProductDocument> searchHits) {
        return searchHits.getSearchHits().stream()
                .map(hit -> {
                    ProductDocument document = hit.getContent();
                    if (!hit.getHighlightField("name").isEmpty()) {
                        String highlightName = hit.getHighlightField("name").getFirst();
                        document.setName(highlightName);
                    }
                    return ProductSearchResponse.from(document);
                })
                .toList();
    }
}
