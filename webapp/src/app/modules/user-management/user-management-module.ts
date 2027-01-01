import { NgModule } from '@angular/core';
import { AsyncPipe, CommonModule } from '@angular/common';
import { UserManagement } from './components/user-management/user-management';
import { UserList } from './components/user-list/user-list';

@NgModule({
  declarations: [UserManagement, UserList],
  imports: [CommonModule, AsyncPipe],
})
export class UserManagementModule {}
