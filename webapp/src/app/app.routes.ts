import { Routes } from '@angular/router';
import { Dashboard } from './modules/dashboard/components/dashboard/dashboard';
import { Settings } from './modules/settings/components/settings/settings';
import { CommonRouteParamKeyEnum } from './enums/common-route-param-key.enum';
import { Login } from './modules/login/components/login';
import { authGuard } from './guards/auth.guard';
import { loginGuard } from './guards/login.guard';
import { resetPasswordGuard } from './guards/reset-password.guard';
import { ResetPassword } from './modules/reset-password/components/reset-password';
import { UserManagement } from './modules/user-management/components/user-management/user-management';
import { ProjectView } from './modules/project-management/components/project-view/project-view';

export const routes: Routes = [
  {
    path: '',
    runGuardsAndResolvers: 'always',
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
      {
        path: `${CommonRouteParamKeyEnum.USER_MANAGEMENT}`,
        component: UserManagement,
      },
      {
        path: `${CommonRouteParamKeyEnum.PROJECT_MANAGEMENT}`,
        component: ProjectView,
      },
    ],
  },
  {
    path: `${CommonRouteParamKeyEnum.LOGIN}`,
    component: Login,
    canActivate: [loginGuard],
  },
  {
    path: `${CommonRouteParamKeyEnum.RESET_PASSWORD}`,
    component: ResetPassword,
    canActivate: [resetPasswordGuard],
  },
  { path: '**', redirectTo: `${CommonRouteParamKeyEnum.DASHBOARD}` },
];
