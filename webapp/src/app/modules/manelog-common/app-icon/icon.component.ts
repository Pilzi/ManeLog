import { Component, input } from '@angular/core';
import { MaterialsIcon } from '../enums/materials.icon';

@Component({
  selector: 'app-icon',
  standalone: false,
  styleUrl: './icon.styles.scss',
  templateUrl: './icon.template.html',
})
export class IconComponent {
  public readonly $icon = input.required<MaterialsIcon>({alias: 'icon'});
}
