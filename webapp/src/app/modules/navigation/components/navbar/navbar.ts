import { Component } from '@angular/core';
import { MaterialsIcon } from '../../../manelog-common/enums/materials.icon';

@Component({
  selector: 'app-navbar',
  standalone: false,
  styleUrl: './navbar.scss',
  templateUrl: './navbar.html',
})
export class Navbar {
  protected readonly MaterialsIcon = MaterialsIcon;
}
