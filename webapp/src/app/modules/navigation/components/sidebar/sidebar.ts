import { Component } from '@angular/core';
import { STATIC_SIDEBAR_ITEMS } from '../../constants/sidebar.constants';
import { MaterialsIcon } from '../../../manelog-common/enums/materials.icon';
import { AuthService } from '../../../manelog-common/services/auth.service';
import { CommonRouteParamKeyEnum } from '../../../../enums/common-route-param-key.enum';
import { Router } from '@angular/router';
import { firstValueFrom, map, Observable } from 'rxjs';
import { PermissionService } from '../../../manelog-common/services/permission.service';
import { ManelogRole } from '../../../manelog-common/enums/manelog-user-role.enum';

@Component({
  selector: 'app-sidebar',
  styleUrl: './sidebar.scss',
  templateUrl: './sidebar.html',
  standalone: false,
})
export class Sidebar {
  protected readonly STATIC_SIDEBAR_ITEMS = STATIC_SIDEBAR_ITEMS;
  protected readonly MaterialsIcon = MaterialsIcon;

  public readonly isAdmin$: Observable<boolean>;

  constructor(
    private readonly authService: AuthService,
    private readonly router: Router,
    private readonly permissionService: PermissionService,
  ) {
    this.isAdmin$ = permissionService.userInfo$.pipe(
      map((userInfo) => userInfo.role !== ManelogRole.MEMBER),
    );
  }

  protected async logout(): Promise<void> {
    void (await firstValueFrom(await this.authService.logout$()));
    await this.router.navigate(['/' + CommonRouteParamKeyEnum.LOGIN]);
  }
}
