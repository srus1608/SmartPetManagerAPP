package com.clinic.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.clinic.model.Pet;
import com.clinic.model.Owner;
import com.clinic.repository.PetRepository;
import com.clinic.repository.OwnerRepository;

@Service
public class PetService {

    private final PetRepository petRepository;
    private final OwnerRepository ownerRepository;

    public PetService(PetRepository petRepository, OwnerRepository ownerRepository) {
        this.petRepository = petRepository;
        this.ownerRepository = ownerRepository;
    }

    public Pet savePet(Pet pet) {
        if (pet.getOwner() != null && pet.getOwner().getId() != null) {
            Owner owner = ownerRepository.findById(pet.getOwner().getId())
                    .orElseThrow(() -> new RuntimeException("Owner not found"));
            pet.setOwner(owner); // attach managed Owner
        } else {
            throw new RuntimeException("Owner ID is required");
        }
        return petRepository.save(pet);
    }

    public List<Pet> getAllPets() {
        return petRepository.findAll();
    }
}
