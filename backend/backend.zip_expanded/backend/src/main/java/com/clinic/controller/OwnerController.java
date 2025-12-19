package com.clinic.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.clinic.model.Owner;
import com.clinic.service.OwnerService;

@RestController
@RequestMapping("/api/owners")
@CrossOrigin("*")
public class OwnerController {

    private final OwnerService service;

    public OwnerController(OwnerService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Owner> saveOwner(@RequestBody Owner owner) {
        return ResponseEntity.ok(service.saveOwner(owner));
    }

    @GetMapping
    public ResponseEntity<List<Owner>> getAllOwners() {
        return ResponseEntity.ok(service.getAllOwners());
    }
}
