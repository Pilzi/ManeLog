import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { ClickedOutsideDirective } from './directives/clicked-outside.directive';
import { Button } from './components/button/button';
import { Popup } from './components/popup/popup';
import { InputField } from './components/input-field/input-field';
import { Icon } from './components/app-icon/icon';
import { Disclaimer } from './components/disclaimer/disclaimer';
import { Dropdown } from './components/dropdown/dropdown';
import { HasValuePipe } from './pipes/has-value-pipe';
import { PresetInputField } from './components/preset-input-field/preset-input-field';
import { IsNotBlank } from './pipes/is-not-blank';

@NgModule({
  declarations: [Icon, InputField, Popup, Button, Disclaimer, Dropdown, PresetInputField],
  imports: [
    CommonModule,
    FormsModule,
    ReactiveFormsModule,
    ClickedOutsideDirective,
    HasValuePipe,
    IsNotBlank,
  ],
  exports: [Icon, InputField, Popup, Button, Disclaimer, Dropdown, PresetInputField],
})
export class ManelogCommonModule {}
