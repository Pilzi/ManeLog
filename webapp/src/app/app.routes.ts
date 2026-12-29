import { Routes } from '@angular/router';
import { Dashboard } from './modules/dashboard/components/dashboard/dashboard';
import { Settings } from './modules/settings/components/settings/settings';
import { CommonRouteParamKeyEnum } from './enums/common-route-param-key.enum';
import { Login } from './modules/login/components/login';
import { authGuard } from './guards/auth.guard';
import { loginGuard } from './guards/login.guard';

export const routes: Routes = [
  {
    path: '',
    runGuardsAndResolvers: "always",
    canActivate: [authGuard],
    children: [
      {
        path: `${CommonRouteParamKeyEnum.DASHBOARD}`,
        component: Dashboard,
      },
      {
        path: `${CommonRouteParamKeyEnum.SETTINGS}`,
        component: Settings,
      },
    ],
  },
  {
    path: `${CommonRouteParamKeyEnum.LOGIN}`,
    component: Login,
    canActivate: [loginGuard],
  },
  { path: '**', redirectTo: `${CommonRouteParamKeyEnum.DASHBOARD}` },
];
