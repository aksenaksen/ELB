package com.example.elb.product.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import lombok.Data;
import org.springframework.data.elasticsearch.annotations.*;

@Document(indexName = "products")
@Setting(settingPath = "/elasticsearch/product-settings.json")
@Data
public class ProductDocument {

    @Id
    private String id;

    @MultiField(
            mainField = @Field(type = FieldType.Text, analyzer = "products_name_analyzer"),
            otherFields = {
                    @InnerField(suffix = "auto_complete", type = FieldType.Search_As_You_Type, analyzer = "nori")
            }
    )
    private String name;

    @Field(type = FieldType.Text, analyzer = "products_description_analyzer")
    private String description;

    @Field(type = FieldType.Integer)
    private int price;

    @Field(type = FieldType.Double)
    private double rating;

    @MultiField( mainField = @Field(type = FieldType.Text, analyzer = "products_category_analyzer"),
    otherFields = {
            @InnerField(suffix = "raw", type = FieldType.Keyword)
    })
    private String category;


    public static ProductDocument from(Product product) {
        ProductDocument productDocument = new ProductDocument();
        productDocument.category = product.getCategory();
        productDocument.description = product.getDescription();
        productDocument.price = product.getPrice();
        productDocument.rating = product.getRating();
        productDocument.name = product.getName();
        productDocument.id = product.getId().toString();
        return productDocument;
    }
}
