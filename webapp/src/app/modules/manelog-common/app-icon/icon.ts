import { Component, input } from '@angular/core';
import { MaterialsIcon } from '../enums/materials.icon';

@Component({
  selector: 'app-icon',
  standalone: false,
  styleUrl: './icon.scss',
  templateUrl: './icon.html',
})
export class Icon {
  public readonly $icon = input.required<MaterialsIcon>({ alias: 'icon' });
  public readonly $size = input<number>(32, { alias: 'size' });
}
