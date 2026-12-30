import { Component } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Router } from '@angular/router';
import { firstValueFrom } from 'rxjs';
import { AuthService } from '../../manelog-common/services/auth.service';
import { hasValue } from '../../manelog-common/utils/helper.util';
import { CommonRouteParamKeyEnum } from '../../../enums/common-route-param-key.enum';
import { InputTypeEnum } from '../../manelog-common/enums/input-type.enum';
import { NEW_PASSWORD_AUTOCOMPLETE_KEY } from '../../manelog-common/constants/autocomplete-key.constants';

@Component({
  selector: 'app-reset-password',
  standalone: false,
  styleUrl: './reset-password.scss',
  templateUrl: './reset-password.html',
})
export class ResetPassword {
  public readonly InputTypeEnum = InputTypeEnum;

  public readonly password = new FormControl('');
  public readonly confirmedPassword = new FormControl('');

  constructor(
    private readonly route: Router,
    private readonly authService: AuthService,
  ) {}

  protected async resetPassword() {
    if (
      this.password.valid &&
      this.confirmedPassword.valid &&
      this.password.getRawValue() === this.confirmedPassword.getRawValue()
    ) {
      const resetResult = await firstValueFrom(
        this.authService.resetPassword$({
          password: this.password.getRawValue(),
        }),
      );

      if (hasValue(resetResult)) {
        await this.route.navigate(['/' + CommonRouteParamKeyEnum.DASHBOARD]);
      }
    }
  }

  protected readonly NEW_PASSWORD_AUTOCOMPLETE_KEY = NEW_PASSWORD_AUTOCOMPLETE_KEY;
}
