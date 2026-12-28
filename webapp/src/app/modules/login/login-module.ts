import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Login } from './components/login';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { ManelogCommonModule } from '../manelog-common/manelog-common-module';

@NgModule({
  declarations: [Login],
  imports: [CommonModule, FormsModule, ReactiveFormsModule, ManelogCommonModule],
})
export class LoginModule {}
