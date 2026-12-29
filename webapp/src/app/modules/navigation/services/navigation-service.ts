import { inject, Injectable, signal, WritableSignal } from '@angular/core';
import { NavigationEnd, Router } from '@angular/router';
import { filter, map, Observable, startWith } from 'rxjs';
import { CommonRouteParamKeyEnum } from '../../../enums/common-route-param-key.enum';

@Injectable({ providedIn: 'root' })
export class NavigationService {
  public readonly $isNavigationActive: WritableSignal<boolean> = signal(true);
  public readonly isNavigationActive$: Observable<boolean>;

  public readonly url$: Observable<string>;
  private readonly router = inject(Router);

  constructor() {
    this.url$ = this.router.events.pipe(
      filter((e): e is NavigationEnd => e instanceof NavigationEnd),
      map((e) => e.urlAfterRedirects),
      startWith(this.router.url),
    );

    this.isNavigationActive$ = this.url$.pipe(
      map(
        (url) =>
          !url.includes(CommonRouteParamKeyEnum.LOGIN) &&
          !url.includes(CommonRouteParamKeyEnum.RESET_PASSWORD),
      ),
    );
  }

  public setIsNavigationActive(isActive: boolean): void {
    this.$isNavigationActive.set(isActive);
  }
}
