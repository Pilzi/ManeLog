import { Component, input, signal, WritableSignal } from '@angular/core';
import { ManeLogUserBean } from '../../../manelog-common/beans/mane-log-user.bean';

@Component({
  selector: 'app-user-list',
  standalone: false,
  styleUrl: './user-list.scss',
  templateUrl: './user-list.html',
})
export class UserList {
  public readonly $users = input.required<ManeLogUserBean[] | null>({ alias: 'users' });
  public readonly $isPopupOpen: WritableSignal<boolean> = signal(false);

  protected setIsPopupOpen(isPopupOpen: boolean): void {
    this.$isPopupOpen.set(isPopupOpen);
  }
}
