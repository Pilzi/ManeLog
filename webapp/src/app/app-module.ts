import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { App } from './app';
import { NavigationModule } from './modules/navigation/navigation-module';
import { RouterOutlet } from '@angular/router';
import { BrowserModule } from '@angular/platform-browser';

@NgModule({
  declarations: [App],
  imports: [BrowserModule, CommonModule, NavigationModule, RouterOutlet],
  bootstrap: [App]
})
export class AppModule {}
