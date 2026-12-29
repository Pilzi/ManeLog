import { CanActivateFn, Router, UrlTree } from '@angular/router';
import { inject } from '@angular/core';
import { catchError, map, Observable, of } from 'rxjs';
import { CommonRouteParamKeyEnum } from '../enums/common-route-param-key.enum';
import { PermissionService } from '../modules/manelog-common/services/permission.service';

export const authGuard: CanActivateFn = (route, state): Observable<boolean | UrlTree> => {
  const permissionService = inject(PermissionService);
  const router = inject(Router);
  const loginTree = router.createUrlTree(['/' + CommonRouteParamKeyEnum.LOGIN]);

  return permissionService.isLoggedIn$.pipe(
    map((isLoggedIn) => (isLoggedIn ? true : loginTree)),
    catchError((e) => of(loginTree)),
  );
};
