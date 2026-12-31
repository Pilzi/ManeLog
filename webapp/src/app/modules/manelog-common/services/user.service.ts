import { HttpService } from './http.service';
import { Injectable } from '@angular/core';
import { AllUsersBean } from '../beans/all-users.bean';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class UserService {
  private readonly USER_CONTROLLER_URL = '/user';

  constructor(private readonly httpService: HttpService) {}

  public getUsers$(): Observable<AllUsersBean> {
    return this.httpService.get$(this.USER_CONTROLLER_URL);
  }
}
