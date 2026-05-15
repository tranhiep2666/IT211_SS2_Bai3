package com.example.it211_ss2_bai3.service;
import com.example.it211_ss2_bai3.model.Item;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ItemService {
    private final Map<Long, Item> database = new HashMap<>();
    public List<Item> getAllItems() {
        return new ArrayList<>(database.values());
    }
    public Optional<Item> getItemById(Long id) {
        return Optional.ofNullable(database.get(id));
    }
    public Item createItem(Item item) {
        database.put(item.getId(), item);
        return item;
    }
    public Optional<Item> updateItem(Long id, Item item) {
        if (!database.containsKey(id)) {
            return Optional.empty();
        }
        item.setId(id);
        database.put(id, item);
        return Optional.of(item);
    }
    public boolean deleteItem(Long id) {
        if (!database.containsKey(id)) {
            return false;
        }
        database.remove(id);
        return true;
    }
}