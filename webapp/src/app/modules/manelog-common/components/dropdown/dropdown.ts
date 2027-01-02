import { Component, effect, input, signal, WritableSignal } from '@angular/core';
import { MaterialsIcon } from '../../enums/materials.icon';

@Component({
  selector: 'app-dropdown',
  standalone: false,
  styleUrl: './dropdown.scss',
  templateUrl: './dropdown.html',
})
export class Dropdown {
  protected readonly MaterialsIcon = MaterialsIcon;

  public readonly $options = input.required<string[]>({ alias: 'options' });
  public readonly $defaultValue = input.required<string>({ alias: 'defaultValue' });
  public readonly $selectedOption: WritableSignal<string> = signal('');

  public readonly $isDropdownOpen: WritableSignal<boolean> = signal(false);

  constructor() {
    effect(() => {
      this.$selectedOption.set(this.$defaultValue());
    });
  }

  protected changeDropdownState(newValue: boolean) {
    this.$isDropdownOpen.set(newValue);
  }

  protected selectOption(option: any) {
    this.$selectedOption.set(option);
  }
}
