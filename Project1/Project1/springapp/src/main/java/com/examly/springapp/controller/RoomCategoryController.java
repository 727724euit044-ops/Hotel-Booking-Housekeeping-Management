package com.examly.springapp.controller;

import com.examly.springapp.model.RoomCategory;
import com.examly.springapp.service.RoomCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/room-categories")
public class RoomCategoryController {

    @Autowired
    private RoomCategoryService service;

    @PostMapping
    public ResponseEntity<RoomCategory> createCategory(@RequestBody RoomCategory roomCategory) {
        if (roomCategory.getCategoryName() == null) {
            return ResponseEntity.badRequest().build();
        }
        RoomCategory saved = service.addRoomCategory(roomCategory);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<RoomCategory>> getAllCategories() {
        List<RoomCategory> categories = service.getAllRoomCategories();
        if (categories.isEmpty()) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(categories);
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> getCategoryById(@PathVariable Long id) {
    return service.getRoomCategoryById(id)
            .<ResponseEntity<?>>map(ResponseEntity::ok)
            .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                                  .body("Room category not found"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RoomCategory> updateCategory(@PathVariable Long id, @RequestBody RoomCategory roomCategory) {
        RoomCategory updated = service.updateRoomCategory(id, roomCategory);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {
        service.deleteRoomCategory(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<Page<RoomCategory>> getCategoriesPaged(@PathVariable int page, @PathVariable int size) {
        Page<RoomCategory> result = service.getRoomCategoriesPaged(PageRequest.of(page, size));
        return ResponseEntity.ok(result);
    }
}

