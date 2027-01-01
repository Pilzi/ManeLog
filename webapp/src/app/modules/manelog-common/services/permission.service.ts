import { Injectable } from '@angular/core';
import { map, Observable, shareReplay } from 'rxjs';
import { AuthService } from './auth.service';
import { hasValue } from '../utils/helper.util';
import { UserInfoBean } from '../beans/user-info.bean';

@Injectable({ providedIn: 'root' })
export class PermissionService {
  public readonly isLoggedIn$: Observable<boolean>;
  public readonly userInfo$: Observable<UserInfoBean>;

  constructor(authService: AuthService) {
    this.userInfo$ = authService.getAuth$().pipe(shareReplay(1));

    this.isLoggedIn$ = this.userInfo$.pipe(
      map((res) => hasValue(res.email)),
    );
  }
}
