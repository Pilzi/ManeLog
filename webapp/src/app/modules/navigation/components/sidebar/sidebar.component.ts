import { Component } from '@angular/core';
import { STATIC_SIDEBAR_ITEMS } from '../../constants/sidebar.constants';
import { MaterialsIcon } from '../../../manelog-common/enums/materials.icon';

@Component({
  selector: 'app-sidebar',
  styleUrl: './sidebar.styles.scss',
  templateUrl: './sidebar.template.html',
  standalone: false,
})
export class Sidebar {
  protected readonly STATIC_SIDEBAR_ITEMS = STATIC_SIDEBAR_ITEMS;
}
