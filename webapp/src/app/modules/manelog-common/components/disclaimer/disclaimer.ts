import { Component, input } from '@angular/core';
import { MaterialsIcon } from '../../enums/materials.icon';
import { IconColor } from '../../enums/icon-color.enum';

@Component({
  selector: 'app-disclaimer',
  standalone: false,
  styleUrl: './disclaimer.scss',
  templateUrl: './disclaimer.html',
})
export class Disclaimer {
  public readonly $text = input.required<string>({alias: 'text'})
  protected readonly MaterialsIcon = MaterialsIcon;
  protected readonly IconColor = IconColor;
}
