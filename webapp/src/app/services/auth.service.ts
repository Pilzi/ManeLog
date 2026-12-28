import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { HttpService } from './http.service';

@Injectable({ providedIn: 'root' })
export class AuthService {

  constructor(private readonly httpService: HttpService) {}

  public getAuth$(): Observable<boolean> {
    return this.httpService.get$("/auth/check")
  }
}

