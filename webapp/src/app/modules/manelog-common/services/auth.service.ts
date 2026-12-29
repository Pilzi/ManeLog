import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { HttpService } from './http.service';
import { LoginRequestBean } from '../beans/login-request.bean';
import { AuthResponseBean } from '../beans/auth-response.bean';
import { UserInfoBean } from '../beans/user-info.bean';

@Injectable({ providedIn: 'root' })
export class AuthService {
  private readonly CHECK_PATH_VARIABLE = '/check';
  private readonly AUTH_CONTROLLER_URL = '/auth';
  private readonly LOGIN_PATH_VARIABLE = '/login';
  private readonly LOGOUT_PATH_VARIABLE = '/logout';
  private readonly SHOW_DEFAULT_LOGIN_CREDENTIALS_PATH_VARIABLE = '/show/default/login/credentials';

  constructor(private readonly httpService: HttpService) {}

  public getAuth$(): Observable<UserInfoBean> {
    return this.httpService.get$(this.AUTH_CONTROLLER_URL + this.CHECK_PATH_VARIABLE);
  }

  public login$(req: LoginRequestBean): Observable<AuthResponseBean> {
    return this.httpService.post$(this.AUTH_CONTROLLER_URL + this.LOGIN_PATH_VARIABLE, req);
  }

  public showDefaultLoginCredentials$(): Observable<boolean> {
    return this.httpService.get$(
      this.AUTH_CONTROLLER_URL + this.SHOW_DEFAULT_LOGIN_CREDENTIALS_PATH_VARIABLE,
    );
  }

  async logout$() {
    return this.httpService.get$(this.AUTH_CONTROLLER_URL + this.LOGOUT_PATH_VARIABLE);
  }
}
