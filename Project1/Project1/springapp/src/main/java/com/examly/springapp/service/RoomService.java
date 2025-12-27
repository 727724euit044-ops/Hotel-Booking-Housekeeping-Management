package com.examly.springapp.service;

import com.examly.springapp.model.Room;

import java.util.List;
import java.util.Optional;

public interface RoomService {
    Room addRoom(Room room);
    Room updateRoom(Long id, Room room);
    Optional<Room> getRoomById(Long id);
    List<Room> getAllRooms();
    void deleteRoom(Long id);
    List<Room> getRoomsByCategoryName(String categoryName);
    List<Room> getRoomByNumber(String roomNumber);
 


}

