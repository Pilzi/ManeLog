import { NgModule, provideBrowserGlobalErrorListeners } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { RouterModule, RouterOutlet } from '@angular/router';

import { App } from './app';
import { NavigationModule } from './modules/navigation/navigation-module';
import { DashboardModule } from './modules/dashboard/dashboard-module';
import { routes } from './app.routes';
import { SettingsModule } from './modules/settings/settings-module';
import { LoginModule } from './modules/login/login-module';
import { AsyncPipe } from '@angular/common';


@NgModule({
  declarations: [App],
  imports: [
    BrowserModule,
    NavigationModule,
    DashboardModule,
    SettingsModule,
    RouterModule.forRoot(routes),
    RouterOutlet,
    LoginModule,
    AsyncPipe,
  ],
  bootstrap: [App],
  providers: [provideBrowserGlobalErrorListeners()],
})
export class AppModule {}
