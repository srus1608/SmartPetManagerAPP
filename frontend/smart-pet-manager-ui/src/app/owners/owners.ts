import { Component, OnInit } from '@angular/core';
import { OwnerService, Owner } from '../services/owner.service';

@Component({
  selector: 'app-owners',
  templateUrl: './owners.html',
  styleUrl: './owners.css'
})
export class Owners implements OnInit {

  owners: Owner[] = [];
  newOwner: Owner = { name: '', phone: '', address: '' };

  constructor(private ownerService: OwnerService) {}

  ngOnInit(): void {
    this.loadOwners();
  }

  loadOwners() {
    this.ownerService.getOwners().subscribe(data => this.owners = data);
  }

  addOwner() {
    this.ownerService.addOwner(this.newOwner).subscribe(() => {
      this.newOwner = { name: '', phone: '', address: '' };
      this.loadOwners();
    });
  }
}
