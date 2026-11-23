import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Sidebar } from './components/sidebar/sidebar';
import { Navbar } from './components/navbar/navbar';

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
