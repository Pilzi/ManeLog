import { Component, input } from '@angular/core';

@Component({
  selector: 'app-button',
  standalone: false,
  styleUrl: './button.scss',
  templateUrl: './button.html',
})
export class Button {
  public readonly $text = input.required<string>({alias: 'text'})
  public readonly $clickable = input<boolean>(true, {alias: 'clickable'})
}
