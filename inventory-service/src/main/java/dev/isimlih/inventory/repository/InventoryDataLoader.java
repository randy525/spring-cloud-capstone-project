package dev.isimlih.inventory.repository;

import com.opencsv.bean.CsvToBeanBuilder;
import dev.isimlih.inventory.config.InventoryProperties;
import dev.isimlih.inventory.model.ProductId;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.InputStreamReader;
import java.io.Reader;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.function.Function;
import java.util.stream.Collectors;

@Slf4j
@Component
@RequiredArgsConstructor
public class InventoryDataLoader {

    private final Random random = new Random();
    private final Map<String, Boolean> availability = new HashMap<>();
    private final InventoryProperties properties;

    @PostConstruct
    public void load() {
        log.info("Loading product availabilities...");

        try (Reader reader = new InputStreamReader(
                new ClassPathResource("dataset.csv").getInputStream())) {

            List<ProductId> products = new CsvToBeanBuilder<ProductId>(reader)
                    .withType(ProductId.class)
                    .withIgnoreLeadingWhiteSpace(true)
                    .withThrowExceptions(false)
                    .build()
                    .parse();

            for (ProductId p : products) {
                if (p.getUniqId() != null && !p.getUniqId().isEmpty()) {
                    availability.put(p.getUniqId(), random.nextInt(100) < properties.availabilityPercentage());
                }
            }

            log.info("Loaded product availabilities: {}", availability.size());

        } catch (Exception e) {
            throw new RuntimeException("Failed to load CSV", e);
        }
    }

    public Map<String, Boolean> getAvailabilityForIds(List<String> ids) {
        return ids.stream()
                .filter(availability::containsKey)
                .collect(Collectors.toMap(Function.identity(), availability::get));
    }

}
