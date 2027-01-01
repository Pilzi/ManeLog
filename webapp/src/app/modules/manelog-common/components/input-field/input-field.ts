import { Component, input } from '@angular/core';
import { FormControl } from '@angular/forms';
import { InputTypeEnum } from '../../enums/input-type.enum';

@Component({
  selector: 'app-input-field',
  standalone: false,
  styleUrl: './input-field.scss',
  templateUrl: './input-field.html',
})
export class InputField {
  public readonly $labelText = input.required<string>({ alias: 'labelText' });
  public readonly $type = input.required<InputTypeEnum>({ alias: 'type' });
  public readonly $formControl = input.required<FormControl<string | null>>({alias: 'control'});
  public readonly $required = input(false, {alias: 'required'})
  public readonly $autocomplete = input<string>('off', {alias: 'autocomplete'})

  public readonly name: string = crypto.randomUUID();
}
