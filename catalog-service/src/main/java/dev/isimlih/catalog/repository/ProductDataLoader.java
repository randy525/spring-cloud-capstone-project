package dev.isimlih.catalog.repository;

import com.opencsv.CSVParser;
import com.opencsv.bean.CsvToBeanBuilder;
import dev.isimlih.catalog.model.Product;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Component
public class ProductDataLoader {

    private final Map<String, Product> byId = new HashMap<>();
    private final Map<String, List<Product>> bySku = new HashMap<>();

    @PostConstruct
    public void load() {
        try {
            log.info("Loading products...");
            Reader reader = new InputStreamReader(
                    new ClassPathResource("dataset.csv").getInputStream()
            );

            List<Product> products = new CsvToBeanBuilder<Product>(reader)
                    .withType(Product.class)
                    .withThrowExceptions(false)
                    .withIgnoreLeadingWhiteSpace(true)
                    .build()
                    .parse();

            for (Product p : products) {
                byId.put(p.getUniqId(), p);

                bySku.computeIfAbsent(p.getSku(), k -> new ArrayList<>()).add(p);
            }

            log.info("Loaded products: {}", byId.size());

        } catch (Exception e) {
            throw new RuntimeException("Failed to load CSV", e);
        }
    }

    public Product getById(String id) {
        return byId.get(id);
    }

    public List<Product> getBySku(String sku) {
        return bySku.getOrDefault(sku, Collections.emptyList());
    }

}
