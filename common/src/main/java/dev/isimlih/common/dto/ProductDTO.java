package dev.isimlih.common.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@Builder
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class ProductDTO {

    private String uniqId;

    private String sku;

    private String nameTitle;

    private String description;

    private String listPrice;

    private String salePrice;

    private String category;

    private String categoryTree;

    private String averageRating;

    private String productUrl;

    private String productImageUrls;

    private String brand;

}
