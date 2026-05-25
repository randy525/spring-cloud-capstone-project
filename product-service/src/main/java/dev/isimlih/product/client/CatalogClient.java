package dev.isimlih.product.client;

import dev.isimlih.common.dto.ProductDTO;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(
        name = "catalog-service",
        fallbackFactory = CatalogClientFallbackFactory.class
)
public interface CatalogClient {

    @GetMapping("/products/{id}")
    ProductDTO getProductByUniqueId(@PathVariable String id);

    @GetMapping("/products")
    List<ProductDTO> getProductsBySku(@RequestParam String sku);

}
