import { CanActivateFn, Router, UrlTree } from '@angular/router';
import { inject } from '@angular/core';
import { catchError, combineLatestWith, map, Observable, of } from 'rxjs';
import { CommonRouteParamKeyEnum } from '../enums/common-route-param-key.enum';
import { PermissionService } from '../modules/manelog-common/services/permission.service';

export const authGuard: CanActivateFn = (route, state): Observable<boolean | UrlTree> => {
  const permissionService = inject(PermissionService);
  const router = inject(Router);
  const loginTree = router.createUrlTree(['/' + CommonRouteParamKeyEnum.LOGIN]);
  const resetPasswordTree = router.createUrlTree(['/' + CommonRouteParamKeyEnum.RESET_PASSWORD]);

  return permissionService.isLoggedIn$.pipe(
    combineLatestWith(permissionService.userInfo$),
    map(([isLoggedIn, userInfo]) => {
      if (!isLoggedIn) {
        return loginTree;
      }
      if (userInfo.forcePasswordChange) {
        return resetPasswordTree;
      }

      return true;
    }),
    catchError((e) => of(loginTree)),
  );
};
