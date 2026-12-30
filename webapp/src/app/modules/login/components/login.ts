import { Component } from '@angular/core';
import { FormControl } from '@angular/forms';
import { MaterialsIcon } from '../../manelog-common/enums/materials.icon';
import { firstValueFrom, Observable } from 'rxjs';
import { AuthService } from '../../manelog-common/services/auth.service';
import { Router } from '@angular/router';
import { CommonRouteParamKeyEnum } from '../../../enums/common-route-param-key.enum';
import { InputTypeEnum } from '../../manelog-common/enums/input-type.enum';
import {
  EMAIL_AUTOCOMPLETE_KEY,
  PASSWORD_AUTOCOMPLETE_KEY,
} from '../../manelog-common/constants/autocomplete-key.constants';

@Component({
  selector: 'app-login',
  standalone: false,
  styleUrl: './login.scss',
  templateUrl: './login.html',
})
export class Login {
  protected readonly InputTypeEnum = InputTypeEnum;
  protected readonly PASSWORD_AUTOCOMPLETE_KEY = PASSWORD_AUTOCOMPLETE_KEY;
  protected readonly EMAIL_AUTOCOMPLETE_KEY = EMAIL_AUTOCOMPLETE_KEY;
  public readonly password = new FormControl('');
  public readonly email = new FormControl('');
  protected readonly MaterialsIcon = MaterialsIcon;

  public readonly showDefaultLoginCredentials$: Observable<boolean>;

  constructor(
    private readonly authService: AuthService,
    private readonly route: Router,
  ) {
    this.showDefaultLoginCredentials$ = authService.showDefaultLoginCredentials$();
  }

  protected async sendLogin() {
    if (this.password.valid && this.email.valid) {
      const loginResult = await firstValueFrom(
        this.authService.login$({
          password: this.password.getRawValue(),
          email: this.email.getRawValue(),
        }),
      );

      if (loginResult != null) {
        await this.route.navigate(['/' + CommonRouteParamKeyEnum.DASHBOARD]);
      }
    }
  }
}
