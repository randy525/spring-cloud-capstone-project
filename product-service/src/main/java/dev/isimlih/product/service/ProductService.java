package dev.isimlih.product.service;

import dev.isimlih.common.dto.ProductDTO;
import dev.isimlih.product.client.CatalogClient;
import dev.isimlih.product.client.InventoryClient;
import dev.isimlih.product.exception.ProductNotAvailableException;
import dev.isimlih.product.exception.ProductNotFoundException;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final CatalogClient catalogClient;

    private final InventoryClient inventoryClient;

    public ProductDTO getById(String id) {

        var product = catalogClient.getProductByUniqueId(id);
        if (product == null) {
            throw new ProductNotFoundException("Product with id [" + id + "] was not found");
        }

        var availability = inventoryClient.getAvailability(List.of(id));

        if (!availability.get(id)) {
            throw new ProductNotAvailableException("Product with id [" + id + "] is not available");
        }

        return product;
    }

    public List<ProductDTO> getBySku(String sku) {
        var products = catalogClient.getProductsBySku(sku);
        var productIds = products.stream().map(ProductDTO::getUniqId).toList();
        var availability = inventoryClient.getAvailability(productIds);

        return products.stream()
                .filter(product -> availability.get(product.getUniqId()))
                .toList();
    }

}
