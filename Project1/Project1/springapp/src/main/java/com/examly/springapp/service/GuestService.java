package com.examly.springapp.service;

import com.examly.springapp.model.Guest;

import java.util.List;
import java.util.Optional;

public interface GuestService {
    Guest addGuest(Guest guest);
    Guest updateGuest(Long id, Guest guest);
    Optional<Guest> getGuestById(Long id);
    List<Guest> getAllGuests();
    void deleteGuest(Long id);
    List<Guest> getGuestsByPhone(String phone);
    List<Guest> getGuestsByEmail(String email);
}

