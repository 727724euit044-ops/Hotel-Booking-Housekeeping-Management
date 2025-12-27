package com.examly.springapp.service;

import com.examly.springapp.model.Room;
import com.examly.springapp.repository.RoomRepo;
import com.examly.springapp.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RoomServiceImpl implements RoomService {

    @Autowired
    private RoomRepo repo;

    @Override
    public Room addRoom(Room room) {
        return repo.save(room);
    }

    @Override
    public Room updateRoom(Long id, Room room) {
        room.setRoomId(id);
        return repo.save(room);
    }

    @Override
    public Optional<Room> getRoomById(Long id) {
        return repo.findById(id);
    }

    @Override
    public List<Room> getAllRooms() {
        return repo.findAllByOrderByRoomIdAsc();
    }

    @Override
    public void deleteRoom(Long id) {
        repo.deleteById(id);
    }

    @Override
    public List<Room> getRoomsByCategoryName(String categoryName) {
        return repo.findByRoomCategory_CategoryName(categoryName);
    }

    @Override
    public List<Room> getRoomByNumber(String roomNumber) {
        return repo.findByRoomNumber(roomNumber);
    }
}

