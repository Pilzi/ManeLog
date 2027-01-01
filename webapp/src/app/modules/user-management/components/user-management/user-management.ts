import { Component, signal, WritableSignal } from '@angular/core';
import { UserService } from '../../../manelog-common/services/user.service';
import { map, merge, Observable, ReplaySubject, scan } from 'rxjs';
import { ManeLogUserBean } from '../../../manelog-common/beans/mane-log-user.bean';

@Component({
  selector: 'app-user-management',
  standalone: false,
  styleUrl: './user-management.scss',
  templateUrl: './user-management.html',
})
export class UserManagement {
  public readonly users$: Observable<ManeLogUserBean[]>;
  public readonly $isPopupOpen: WritableSignal<boolean> = signal(false);
  public readonly updatedUsersSubject$ = new ReplaySubject<ManeLogUserBean[]>(1);
  public readonly updatedUsers$: Observable<ManeLogUserBean[]> = this.updatedUsersSubject$.asObservable();
  public readonly displayUsers$: Observable<ManeLogUserBean[]>;

  constructor(userService: UserService) {
    this.users$ = userService.getUsers$().pipe(map((allUsers) => allUsers.users ?? []));

    this.displayUsers$ = merge(this.updatedUsers$, this.users$).pipe(
      scan((acc: ManeLogUserBean[], curr: ManeLogUserBean[]) => [...acc, ...curr], []),
    );
  }

  protected setIsPopupOpen(isPopupOpen: boolean): void {
    this.$isPopupOpen.set(isPopupOpen);
  }

  protected async addNewUser($event: ManeLogUserBean) {
    this.updatedUsersSubject$.next([$event]);
  }
}
