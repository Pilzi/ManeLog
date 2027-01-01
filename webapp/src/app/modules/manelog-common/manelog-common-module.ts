import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { ClickedOutsideDirective } from './directives/clicked-outside.directive';
import { Button } from './components/button/button';
import { Popup } from './components/popup/popup';
import { InputField } from './components/input-field/input-field';
import { Icon } from './components/app-icon/icon';
import { Disclaimer } from './components/disclaimer/disclaimer';

@NgModule({
  declarations: [Icon, InputField, Popup, Button, Disclaimer],
  imports: [CommonModule, FormsModule, ReactiveFormsModule, ClickedOutsideDirective],
  exports: [Icon, InputField, Popup, Button, Disclaimer],
})
export class ManelogCommonModule {}
