package com.clinic.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.clinic.model.Pet;
import com.clinic.service.PetService;

@RestController
@RequestMapping("/api/pets")
@CrossOrigin("*")
public class PetController {

    private final PetService service;

    public PetController(PetService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Pet> savePet(@RequestBody Pet pet) {
        Pet savedPet = service.savePet(pet);
        return ResponseEntity.ok(savedPet);
    }

    @GetMapping
    public ResponseEntity<List<Pet>> getAllPets() {
        return ResponseEntity.ok(service.getAllPets());
    }
}
