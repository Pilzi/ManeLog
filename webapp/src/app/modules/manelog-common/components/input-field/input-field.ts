import { Component, computed, input, Signal } from '@angular/core';
import { FormControl } from '@angular/forms';
import { InputTypeEnum } from '../../enums/input-type.enum';
import { hasValue } from '../../utils/helper.util';

@Component({
  selector: 'app-input-field',
  standalone: false,
  styleUrl: './input-field.scss',
  templateUrl: './input-field.html',
})
export class InputField {
  public readonly $labelText = input<string | null>(null, { alias: 'labelText' });
  public readonly $type = input<InputTypeEnum>(InputTypeEnum.TEXT, { alias: 'type' });
  public readonly $formControl = input.required<FormControl<string | null>>({ alias: 'control' });
  public readonly $required = input(false, { alias: 'required' });
  public readonly $autocomplete = input<string>('off', { alias: 'autocomplete' });
  public readonly $transparent = input<boolean>(false, { alias: 'transparent' });
  public readonly $pattern = input<RegExp | null>(null, { alias: 'pattern' });

  public readonly $isValidOption: Signal<boolean>;

  public readonly name: string = crypto.randomUUID();

  constructor() {
    this.$isValidOption = computed(() => {
      const pattern = this.$pattern();
      if (!hasValue(pattern)) {
        return true;
      }

      return pattern.test(this.$formControl().getRawValue() ?? '');
    });
  }
}
