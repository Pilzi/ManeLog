import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Login } from './components/login';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

@NgModule({
  declarations: [Login],
  imports: [CommonModule, FormsModule, ReactiveFormsModule],
})
export class LoginModule {}
