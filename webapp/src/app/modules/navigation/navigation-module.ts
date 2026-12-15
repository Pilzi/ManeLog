import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Sidebar } from './components/sidebar/sidebar';
import { Navbar } from './components/navbar/navbar';
import { RouterLink } from '@angular/router';
import { ManelogCommonModule } from '../manelog-common/manelog-common-module';
import { NavigationService } from './services/navigation-service';

@NgModule({
  declarations: [Sidebar, Navbar],
  imports: [CommonModule, RouterLink, ManelogCommonModule],
  exports: [Navbar, Sidebar],
})
export class NavigationModule {}
