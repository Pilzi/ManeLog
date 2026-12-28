import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { AuthService } from './auth.service';

@Injectable({ providedIn: 'root' })
export class PermissionService {
  public readonly isLoggedIn$: Observable<boolean>;

  constructor(authService: AuthService) {
    this.isLoggedIn$ = authService.getAuth$();
  }
}
