import { HttpService } from './http.service';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { EmailPasswordBean } from '../beans/email-password.bean';
import { AllUsersBean } from '../beans/user/all-users.bean';

@Injectable({ providedIn: 'root' })
export class UserService {
  private readonly USER_CONTROLLER_URL = '/user';
  private readonly CREATE_USER_PATH_VARIABLE = '/create';

  constructor(private readonly httpService: HttpService) {}

  public getUsers$(): Observable<AllUsersBean> {
    return this.httpService.get$(this.USER_CONTROLLER_URL);
  }

  public createUser$(req: EmailPasswordBean): Observable<void> {
    return this.httpService.post$(this.USER_CONTROLLER_URL + this.CREATE_USER_PATH_VARIABLE, req);
  }
}
