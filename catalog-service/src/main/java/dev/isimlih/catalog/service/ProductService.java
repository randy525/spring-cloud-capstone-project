package dev.isimlih.catalog.service;

import dev.isimlih.common.dto.ProductDTO;
import dev.isimlih.catalog.model.Product;
import dev.isimlih.catalog.repository.ProductDataLoader;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductDataLoader productDataLoader;

    public ProductDTO getById(String id) {
        Product product = productDataLoader.getById(id);

        if (product == null) {
            return null;
        }

        return mapToDto(product);
    }

    public List<ProductDTO> getBySku(String sku) {
        List<Product> products = productDataLoader.getBySku(sku);

        return products.stream()
                .map(this::mapToDto)
                .toList();
    }

    private ProductDTO mapToDto(Product product) {
        return ProductDTO.builder()
                .uniqId(product.getUniqId())
                .sku(product.getSku())
                .nameTitle(product.getNameTitle())
                .description(product.getDescription())
                .listPrice(product.getListPrice())
                .salePrice(product.getSalePrice())
                .category(product.getCategory())
                .categoryTree(product.getCategoryTree())
                .averageRating(product.getAverageRating())
                .productUrl(product.getProductUrl())
                .productImageUrls(product.getProductImageUrls())
                .brand(product.getBrand())
                .build();
    }

}
