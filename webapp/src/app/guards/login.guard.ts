import { CanActivateFn, Router, UrlTree } from '@angular/router';
import { inject } from '@angular/core';
import { PermissionService } from '../services/permission.service';
import { catchError, map, Observable, of } from 'rxjs';
import { CommonRouteParamKeyEnum } from '../enums/common-route-param-key.enum';

export const loginGuard: CanActivateFn = (route, state): Observable<boolean | UrlTree> => {
  const permissionService = inject(PermissionService);
  const router = inject(Router);
  const dashboardTree = router.createUrlTree(['/' + CommonRouteParamKeyEnum.DASHBOARD]);

  return permissionService.isLoggedIn$.pipe(
    map((isLoggedIn) => (isLoggedIn ? dashboardTree : true)),
    catchError(() => of(true)),
  );
};
