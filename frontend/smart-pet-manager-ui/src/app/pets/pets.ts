import { Component, OnInit } from '@angular/core';
import { PetService, Pet } from '../services/pet.service';
import { OwnerService, Owner } from '../services/owner.service';

@Component({
  selector: 'app-pets',
  templateUrl: './pets.html',
  styleUrl: './pets.css'
})
export class Pets implements OnInit {

  pets: Pet[] = [];
  owners: Owner[] = [];
  newPet: Pet = { petName: '', type: '', age: 0, owner: { id: 0, name: '', phone: '', address: '' } };

  constructor(private petService: PetService, private ownerService: OwnerService) {}

  ngOnInit(): void {
    this.loadPets();
    this.loadOwners();
  }

  loadPets() { this.petService.getPets().subscribe(data => this.pets = data); }
  loadOwners() { this.ownerService.getOwners().subscribe(data => this.owners = data); }

  addPet() {
    this.petService.addPet(this.newPet).subscribe(() => {
      this.newPet = { petName: '', type: '', age: 0, owner: { id: 0, name: '', phone: '', address: '' } };
      this.loadPets();
    });
  }
}
