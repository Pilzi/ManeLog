import { Component, output } from '@angular/core';
import { InputTypeEnum } from '../../../manelog-common/enums/input-type.enum';
import { FormControl } from '@angular/forms';

@Component({
  selector: 'app-new-user-popup',
  standalone: false,
  styleUrl: './new-user-popup.scss',
  templateUrl: './new-user-popup.html',
})
export class NewUserPopup {
  protected readonly InputTypeEnum = InputTypeEnum;

  public readonly email = new FormControl('');
  public readonly password = new FormControl('');
  public readonly confirmPassword = new FormControl('');

  public readonly clickedOutside = output<void>();

  protected hidePopup() {
    this.clickedOutside.emit();
  }
}
