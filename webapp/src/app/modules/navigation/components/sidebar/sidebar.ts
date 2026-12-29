import { Component } from '@angular/core';
import { STATIC_SIDEBAR_ITEMS } from '../../constants/sidebar.constants';
import { MaterialsIcon } from '../../../manelog-common/enums/materials.icon';
import { AuthService } from '../../../manelog-common/services/auth.service';
import { CommonRouteParamKeyEnum } from '../../../../enums/common-route-param-key.enum';
import { Router } from '@angular/router';
import { firstValueFrom } from 'rxjs';

@Component({
  selector: 'app-sidebar',
  styleUrl: './sidebar.scss',
  templateUrl: './sidebar.html',
  standalone: false,
})
export class Sidebar {
  protected readonly STATIC_SIDEBAR_ITEMS = STATIC_SIDEBAR_ITEMS;
  protected readonly MaterialsIcon = MaterialsIcon;

  constructor(
    private readonly authService: AuthService,
    private readonly router: Router,
  ) {}

  protected async logout(): Promise<void> {
    void await firstValueFrom(await this.authService.logout$());
    await this.router.navigate(['/' + CommonRouteParamKeyEnum.LOGIN]);
  }
}
