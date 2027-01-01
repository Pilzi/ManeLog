import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Icon } from './app-icon/icon';
import { InputField } from './input-field/input-field';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { Popup } from './popup/popup';
import { Button } from './button/button';

@NgModule({
  declarations: [Icon, InputField, Popup, Button],
  imports: [CommonModule, FormsModule, ReactiveFormsModule],
  exports: [Icon, InputField, Popup, Button],
})
export class ManelogCommonModule {}
