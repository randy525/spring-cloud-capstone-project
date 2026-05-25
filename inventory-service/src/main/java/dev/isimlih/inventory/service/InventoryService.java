package dev.isimlih.inventory.service;

import dev.isimlih.inventory.repository.InventoryDataLoader;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final InventoryDataLoader inventoryDataLoader;

    public Map<String, Boolean> getAvailabilityForIds(List<String> ids) {
        return inventoryDataLoader.getAvailabilityForIds(ids);
    }

}
