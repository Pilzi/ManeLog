import { Routes } from '@angular/router';
import { Dashboard } from './modules/dashboard/components/dashboard/dashboard';
import { Settings } from './modules/settings/components/settings/settings';
import { CommonRouteParamKeyEnum } from './enums/common-route-param-key.enum';

export const routes: Routes = [
  {
    path: `${CommonRouteParamKeyEnum.DASHBOARD}`,
    component: Dashboard,
  },
  {
    path: `${CommonRouteParamKeyEnum.SETTINGS}`,
    component: Settings,
  },
  { path: '**', redirectTo: `${CommonRouteParamKeyEnum.DASHBOARD}` },
];
