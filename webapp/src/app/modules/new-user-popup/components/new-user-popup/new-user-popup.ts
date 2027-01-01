import { Component, output } from '@angular/core';
import { InputTypeEnum } from '../../../manelog-common/enums/input-type.enum';
import { FormControl } from '@angular/forms';
import { UserService } from '../../../manelog-common/services/user.service';
import { firstValueFrom } from 'rxjs';
import { ManeLogUserBean } from '../../../manelog-common/beans/mane-log-user.bean';
import { ManelogUserRole } from '../../../manelog-common/enums/manelog-user-role.enum';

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
  public readonly addNewUser = output<ManeLogUserBean>();

  constructor(private readonly userService: UserService) {
  }

  protected hidePopup() {
    this.clickedOutside.emit();
  }

  protected async createUser() {
    if (this.isClickable()) {
      const email = this.email.getRawValue();
      const password = this.password.getRawValue();

      await firstValueFrom(this.userService.createUser$({email, password}));
      this.clickedOutside.emit();
      this.addNewUser.emit({ email: email ?? '' , role: ManelogUserRole.MEMBER, forceSecretChange: true });
    }
  }

  protected isClickable(): boolean {
    return this.email.valid && this.password.valid && this.password.getRawValue() === this.confirmPassword.getRawValue()
  }
}
