import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ManelogCommonModule } from '../manelog-common/manelog-common-module';
import { ReactiveFormsModule } from '@angular/forms';
import { ResetPassword } from './components/reset-password';

@NgModule({
  declarations: [ResetPassword],
  exports: [ResetPassword],
  imports: [CommonModule, ReactiveFormsModule, ManelogCommonModule],
})
export class ResetPasswordModule {}
