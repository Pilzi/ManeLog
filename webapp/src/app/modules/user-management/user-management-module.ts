import { NgModule } from '@angular/core';
import { AsyncPipe, CommonModule } from '@angular/common';
import { UserManagement } from './components/user-management/user-management';
import { UserList } from './components/user-list/user-list';
import { ManelogCommonModule } from '../manelog-common/manelog-common-module';
import { NewUserPopup } from './components/new-user-popup/new-user-popup';

@NgModule({
  declarations: [UserManagement, UserList, NewUserPopup],
  imports: [CommonModule, AsyncPipe, ManelogCommonModule],
})
export class UserManagementModule {}
