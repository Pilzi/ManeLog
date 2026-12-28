import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { HttpService } from './http.service';
import { LoginRequestBean } from '../beans/login-request.bean';
import { AuthResponseBean } from '../beans/auth-response.bean';

@Injectable({ providedIn: 'root' })
export class AuthService {
  private readonly CHECK_PATH_VARIABLE = '/check';
  private readonly AUTH_CONTROLLER_URL = '/auth';
  private readonly LOGIN_PATH_VARIABLE = '/login';

  constructor(private readonly httpService: HttpService) {}

  public getAuth$(): Observable<boolean> {
    return this.httpService.get$(this.AUTH_CONTROLLER_URL + this.CHECK_PATH_VARIABLE);
  }

  public login$(req: LoginRequestBean): Observable<AuthResponseBean> {
    return this.httpService.post$(this.AUTH_CONTROLLER_URL + this.LOGIN_PATH_VARIABLE, req);
  }
}
