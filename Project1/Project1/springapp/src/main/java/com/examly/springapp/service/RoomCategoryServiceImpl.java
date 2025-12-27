package com.examly.springapp.service;

import com.examly.springapp.model.RoomCategory;
import com.examly.springapp.repository.RoomCategoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RoomCategoryServiceImpl implements RoomCategoryService {

    @Autowired
    private RoomCategoryRepo repo;

    @Override
    public RoomCategory addRoomCategory(RoomCategory roomCategory) {
        return repo.save(roomCategory);
    }

    @Override
    public RoomCategory updateRoomCategory(Long id, RoomCategory roomCategory) {
        roomCategory.setCategoryId(id);
        return repo.save(roomCategory);
    }

    @Override
    public Optional<RoomCategory> getRoomCategoryById(Long id) {
        return repo.findById(id);
    }

    @Override
    public List<RoomCategory> getAllRoomCategories() {
        return repo.findAll();
    }

    @Override
    public void deleteRoomCategory(Long id) {
        repo.deleteById(id);
    }

    @Override
    public Page<RoomCategory> getRoomCategoriesPaged(Pageable pageable) {
        return repo.findAll(pageable);
    }
}

