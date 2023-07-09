package com.example.demo.service;

import com.example.demo.domain.Inventory;

import java.util.List;

public interface InventoryService {
    List<Inventory> getAllInventory();
    Inventory getInventoryById(Long id);
    Inventory saveInventory(Inventory inventory);
}
