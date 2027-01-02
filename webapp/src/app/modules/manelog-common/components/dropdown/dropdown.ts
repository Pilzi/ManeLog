import { Component, computed, effect, input, Signal, signal, WritableSignal } from '@angular/core';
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
  public readonly $displayOptions: Signal<string[]>;
  public readonly $defaultValue = input.required<string>({ alias: 'defaultValue' });
  public readonly $selectedOption: WritableSignal<string> = signal('');

  public readonly $isDropdownOpen: WritableSignal<boolean> = signal(false);

  constructor() {
    this.$displayOptions = computed(() => this.$options().filter(option => option !== this.$selectedOption()));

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
