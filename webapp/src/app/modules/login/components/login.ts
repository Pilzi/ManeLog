import { Component } from '@angular/core';
import { FormControl } from '@angular/forms';

@Component({
  selector: 'app-login',
  standalone: false,
  styleUrl: './login.scss',
  templateUrl: './login.html',
})
export class Login {
  public readonly password = new FormControl('');
  public readonly email = new FormControl('');

  constructor() {}

  protected sendLogin() {
    if (this.password.valid && this.email.valid) {
      // TODO send backend request
    }
  }
}
