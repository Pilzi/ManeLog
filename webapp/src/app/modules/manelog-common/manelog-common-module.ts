import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Icon } from './app-icon/icon';
import { InputField } from './input-field/input-field';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

@NgModule({
  declarations: [Icon, InputField],
  imports: [CommonModule, FormsModule, ReactiveFormsModule],
  exports: [Icon, InputField],
})
export class ManelogCommonModule {}
