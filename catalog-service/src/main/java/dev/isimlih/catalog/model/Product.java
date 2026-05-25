package dev.isimlih.catalog.model;

import com.opencsv.bean.CsvBindByName;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class Product {

    @CsvBindByName(column = "uniq_id")
    private String uniqId;

    @CsvBindByName(column = "sku")
    private String sku;

    @CsvBindByName(column = "name_title")
    private String nameTitle;

    @CsvBindByName(column = "description")
    private String description;

    @CsvBindByName(column = "list_price")
    private String listPrice;

    @CsvBindByName(column = "sale_price")
    private String salePrice;

    @CsvBindByName(column = "category")
    private String category;

    @CsvBindByName(column = "category_tree")
    private String categoryTree;

    @CsvBindByName(column = "average_product_rating")
    private String averageRating;

    @CsvBindByName(column = "product_url")
    private String productUrl;

    @CsvBindByName(column = "product_image_urls")
    private String productImageUrls;

    @CsvBindByName(column = "brand")
    private String brand;


}
