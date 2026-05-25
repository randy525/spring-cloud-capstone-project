package dev.isimlih.inventory.controller;

import dev.isimlih.inventory.service.InventoryService;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService service;

    @PostMapping("/availability")
    public Map<String, Boolean> getById(@RequestBody List<String> ids) {
        return service.getAvailabilityForIds(ids);
    }

}
