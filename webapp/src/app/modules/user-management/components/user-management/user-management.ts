import { Component } from '@angular/core';
import { UserService } from '../../../manelog-common/services/user.service';
import { map, Observable } from 'rxjs';
import { ManeLogUserBean } from '../../../manelog-common/beans/mane-log-user.bean';

@Component({
  selector: 'app-user-management',
  standalone: false,
  styleUrl: './user-management.scss',
  templateUrl: './user-management.html',
})
export class UserManagement {
  public readonly users$: Observable<ManeLogUserBean[]>;

  constructor(userService: UserService) {
    this.users$ = userService.getUsers$().pipe(map((allUsers) => allUsers.users ?? []));
  }
}
