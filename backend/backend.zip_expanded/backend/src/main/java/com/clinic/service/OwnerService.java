package com.clinic.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.clinic.model.Owner;
import com.clinic.repository.OwnerRepository;

@Service
public class OwnerService {

    private final OwnerRepository repository;

    public OwnerService(OwnerRepository repository) {
        this.repository = repository;
    }

    public Owner saveOwner(Owner owner) {
        return repository.save(owner);
    }

    public List<Owner> getAllOwners() {
        return repository.findAll();
    }
}
