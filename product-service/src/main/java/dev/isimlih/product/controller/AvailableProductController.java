package dev.isimlih.product.controller;

import dev.isimlih.common.dto.ProductDTO;
import dev.isimlih.product.service.ProductService;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class AvailableProductController {

    private final ProductService service;

    @GetMapping("/{id}")
    public ProductDTO getById(@PathVariable String id) {
        return service.getById(id);
    }

    @GetMapping
    public List<ProductDTO> getBySku(@RequestParam String sku) {
        return service.getBySku(sku);
    }

}
