package dev.isimlih.product.client;

import dev.isimlih.common.dto.ProductDTO;

import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Component
public class CatalogClientFallbackFactory implements FallbackFactory<CatalogClient> {

    @Override
    public CatalogClient create(Throwable cause) {
        return new CatalogClient() {

            @Override
            public ProductDTO getProductByUniqueId(String uniqueId) {
                throw new ResponseStatusException(
                        HttpStatus.SERVICE_UNAVAILABLE,
                        "Catalog service is unavailable",
                        cause
                );
            }

            @Override
            public List<ProductDTO> getProductsBySku(String sku) {
                throw new ResponseStatusException(
                        HttpStatus.SERVICE_UNAVAILABLE,
                        "Catalog service is unavailable",
                        cause
                );
            }
        };
    }

}
