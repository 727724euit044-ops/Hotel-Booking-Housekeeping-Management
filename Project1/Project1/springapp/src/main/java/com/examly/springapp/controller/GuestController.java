package com.examly.springapp.controller;

import com.examly.springapp.model.Guest;
import com.examly.springapp.service.GuestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/guests")
public class GuestController {

    @Autowired
    private GuestService service;

    @PostMapping
    public ResponseEntity<Guest> addGuest(@RequestBody Guest guest) {
        return new ResponseEntity<>(service.addGuest(guest), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Guest>> getAllGuests() {
        return ResponseEntity.ok(service.getAllGuests());
    }
    @GetMapping("/{id}")
    public ResponseEntity<Guest> getGuestById(@PathVariable Long id) {
    return service.getGuestById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());

    }

    @PutMapping("/{id}")
    public ResponseEntity<Guest> updateGuest(@PathVariable Long id, @RequestBody Guest guest) {
        return ResponseEntity.ok(service.updateGuest(id, guest));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGuest(@PathVariable Long id) {
        service.deleteGuest(id);
        return ResponseEntity.ok().build();
    }

   @GetMapping("/phone/{phone}")
public ResponseEntity<?> getGuestsByPhone(@PathVariable String phone) {

    List<Guest> guests = service.getGuestsByPhone(phone);

    if (guests == null || guests.isEmpty()) {
        return ResponseEntity
                .status(HttpStatus.NO_CONTENT)
                .body("No guest found with phone: " + phone);
    }

    return ResponseEntity.ok(guests);
}

    @GetMapping("/email/{email}")
    public ResponseEntity<?> getGuestsByEmail(@PathVariable String email) {
        List<Guest> guests = service.getGuestsByEmail(email);
        if (guests.isEmpty()) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(guests);
    }
}

