import { Routes } from '@angular/router';
import { Dashboard } from './modules/dashboard/components/dashboard/dashboard.component';
import { Settings } from './modules/settings/components/settings/settings.component';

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
