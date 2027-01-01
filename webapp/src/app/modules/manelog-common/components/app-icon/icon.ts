import { Component, input } from '@angular/core';
import { MaterialsIcon } from '../../enums/materials.icon';
import { IconColor } from '../../enums/icon-color.enum';

@Component({
  selector: 'app-icon',
  standalone: false,
  styleUrl: './icon.scss',
  templateUrl: './icon.html',
})
export class Icon {
  public readonly $icon = input.required<MaterialsIcon>({alias: 'icon'});
  public readonly $color = input<IconColor>(IconColor.GRAY, {alias: 'color'});
}
