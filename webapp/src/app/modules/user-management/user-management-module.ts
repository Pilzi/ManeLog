import { NgModule } from '@angular/core';
import { AsyncPipe, CommonModule } from '@angular/common';
import { UserManagement } from './components/user-management/user-management';
import { UserList } from './components/user-list/user-list';
import { ManelogCommonModule } from '../manelog-common/manelog-common-module';
import { NewUserPopupModule } from '../new-user-popup/new-user-popup-module';

@NgModule({
  declarations: [UserManagement, UserList],
  imports: [CommonModule, AsyncPipe, ManelogCommonModule, NewUserPopupModule],
})
export class UserManagementModule {}
