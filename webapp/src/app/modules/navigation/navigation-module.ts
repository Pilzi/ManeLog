import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Sidebar } from './components/sidebar/sidebar.component';
import { Navbar } from './components/navbar/navbar.component';
import { RouterLink } from '@angular/router';
import { ManelogCommonModule } from '../manelog-common/manelog-common-module';


@NgModule({
  declarations: [Sidebar, Navbar],
  imports: [CommonModule, RouterLink, ManelogCommonModule],
  exports: [Navbar, Sidebar],
})
export class NavigationModule {}
