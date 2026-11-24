import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Sidebar } from './components/sidebar/sidebar.component';
import { Navbar } from './components/navbar/navbar.component';

@NgModule({
  declarations: [
    Sidebar,
    Navbar
  ],
  imports: [
    CommonModule
  ],
  exports: [
    Navbar,
    Sidebar
  ],
})
export class NavigationModule {}
