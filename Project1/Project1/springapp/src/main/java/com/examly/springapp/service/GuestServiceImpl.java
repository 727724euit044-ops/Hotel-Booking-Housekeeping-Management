package com.examly.springapp.service;

import com.examly.springapp.model.Guest;
import com.examly.springapp.repository.GuestRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GuestServiceImpl implements GuestService {

    @Autowired
    private GuestRepo repo;

    @Override
    public Guest addGuest(Guest guest) {
        return repo.save(guest);
    }

    @Override
    public Guest updateGuest(Long id, Guest guest) {
        guest.setGuestId(id);
        return repo.save(guest);
    }

    @Override
    public Optional<Guest> getGuestById(Long id) {
        return repo.findById(id);
    }

    @Override
    public List<Guest> getAllGuests() {
        return repo.findAll();
    }

    @Override
    public void deleteGuest(Long id) {
        repo.deleteById(id);
    }

    @Override
    public List<Guest> getGuestsByPhone(String phone) {
        return repo.findByPhone(phone);
    }

    @Override
    public List<Guest> getGuestsByEmail(String email) {
        return repo.findByEmail(email);
    }
}

