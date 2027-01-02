import { Component, computed, effect, input, signal, Signal, WritableSignal } from '@angular/core';
import { MaterialsIcon } from '../../enums/materials.icon';
import { FormControl } from '@angular/forms';
import { hasValue } from '../../utils/helper.util';
import { toSignal } from '@angular/core/rxjs-interop';

@Component({
  selector: 'app-preset-input-field',
  standalone: false,
  styleUrl: './preset-input-field.scss',
  templateUrl: './preset-input-field.html',
})
export class PresetInputField {
  protected readonly MaterialsIcon = MaterialsIcon;

  public readonly $options = input.required<string[]>({ alias: 'options' });
  public readonly $defaultValue = input.required<string>({ alias: 'defaultValue' });
  public readonly $pattern = input<RegExp | null>(null, { alias: 'pattern' });
  public readonly $label = input<string | null>(null, { alias: 'label' });

  public readonly $displayOptions: Signal<string[]>;
  public readonly $selectedOption: WritableSignal<string> = signal('');
  public readonly $isValidOption: Signal<boolean>;

  public readonly value = new FormControl<string>('');
  public readonly $value: Signal<string | null | undefined>;

  public readonly $isDropdownOpen: WritableSignal<boolean> = signal(false);

  constructor() {
    effect(() => {
      this.$selectedOption.set(this.$defaultValue());
    });

    this.$value = toSignal(this.value.valueChanges);

    this.$displayOptions = computed(() =>
      this.$options().filter((option) => option !== this.$selectedOption()),
    );

    this.$isValidOption = computed(() => {
      const pattern = this.$pattern();
      if (!hasValue(pattern)) {
        return true;
      }

      return pattern.test(this.$value() ?? '');
    });
  }

  protected changeDropdownState(newValue: boolean) {
    this.$isDropdownOpen.set(newValue);
  }

  protected selectOption(option: string) {
    this.$selectedOption.set(option);
    this.value.setValue(option);
  }
}

