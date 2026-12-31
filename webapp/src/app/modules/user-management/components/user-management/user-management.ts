import { Component, Signal } from '@angular/core';
import { UserService } from '../../../manelog-common/services/user.service';
import { AllUsersBean } from '../../../manelog-common/beans/all-users.bean';
import { map, Observable } from 'rxjs';
import { ManelogUserBean } from '../../../manelog-common/beans/manelog-user.bean';

@Component({
  selector: 'app-user-management',
  standalone: false,
  styleUrl: './user-management.scss',
  templateUrl: './user-management.html',
})
export class UserManagement {
  public readonly users$: Observable<ManelogUserBean[]>;

  constructor(userService: UserService) {
    this.users$ = userService.getUsers$().pipe(
      map(allUsers => allUsers.users),
    );
  }
}
