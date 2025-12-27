package com.examly.springapp.service;

import com.examly.springapp.model.RoomCategory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface RoomCategoryService {
    RoomCategory addRoomCategory(RoomCategory roomCategory);
    RoomCategory updateRoomCategory(Long id, RoomCategory roomCategory);
    Optional<RoomCategory> getRoomCategoryById(Long id);
    List<RoomCategory> getAllRoomCategories();
    void deleteRoomCategory(Long id);
    Page<RoomCategory> getRoomCategoriesPaged(Pageable pageable);
}

