import { Routes } from '@angular/router';
import { Dashboard } from './modules/dashboard/components/dashboard/dashboard';
import { Settings } from './modules/settings/components/settings/settings';

export const routes: Routes = [
  {
    path: '',
    component: Dashboard,
  },
  {
    path: 'settings',
    component: Settings,
  },
];
