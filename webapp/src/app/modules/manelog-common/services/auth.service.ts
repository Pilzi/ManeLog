import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { HttpService } from './http.service';
import { EmailPasswordBean } from '../beans/email-password.bean';
import { AuthResponseBean } from '../beans/auth-response.bean';
import { ResetPasswordRequestBean } from '../beans/reset-password-request.bean';
import { UserInfoBean } from '../beans/user/user-info.bean';

@Injectable({ providedIn: 'root' })
export class AuthService {
  private readonly CHECK_PATH_VARIABLE = '/check';
  private readonly AUTH_CONTROLLER_URL = '/auth';
  private readonly LOGIN_PATH_VARIABLE = '/login';
  private readonly LOGOUT_PATH_VARIABLE = '/logout';
  private readonly SHOW_DEFAULT_LOGIN_CREDENTIALS_PATH_VARIABLE = '/show/default/login/credentials';
  private readonly RESET_PASSWORD_PATH_VARIABLE = '/reset/password';

  constructor(private readonly httpService: HttpService) {}

  public getAuth$(): Observable<UserInfoBean> {
    return this.httpService.get$(this.AUTH_CONTROLLER_URL + this.CHECK_PATH_VARIABLE);
  }

  public login$(req: EmailPasswordBean): Observable<AuthResponseBean> {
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

  public resetPassword$(body: ResetPasswordRequestBean): Observable<boolean> {
    return this.httpService.post$(this.AUTH_CONTROLLER_URL + this.RESET_PASSWORD_PATH_VARIABLE, body);
  }
}
