import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { NewUserPopup } from './components/new-user-popup/new-user-popup';
import { ManelogCommonModule } from '../manelog-common/manelog-common-module';

@NgModule({
  declarations: [NewUserPopup],
  imports: [CommonModule, ManelogCommonModule],
  exports: [NewUserPopup],
})
export class NewUserPopupModule {}
