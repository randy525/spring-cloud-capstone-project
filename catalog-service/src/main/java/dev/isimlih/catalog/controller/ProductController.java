package dev.isimlih.catalog.controller;

import dev.isimlih.common.dto.ProductDTO;
import dev.isimlih.catalog.service.ProductService;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Random;

import static dev.isimlih.common.util.SleepUtil.randomSleep;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final static Random random = new Random();

    private final ProductService service;

    @GetMapping("/{id}")
    public ProductDTO getById(@PathVariable String id) {
        randomSleep(3000, 30);
        return service.getById(id);
    }

    @GetMapping
    public List<ProductDTO> getBySku(@RequestParam String sku) {
        randomSleep(3000, 30);
        return service.getBySku(sku);
    }

}
