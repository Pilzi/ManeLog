import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { HttpClient } from '@angular/common/http';

@Injectable({ providedIn: 'root' })
export class HttpService {
  private readonly BASE_URL = 'http://localhost:8080';

  constructor(private readonly http: HttpClient) {}

  public get$(url: string): Observable<any> {
    return this.http.get(this.BASE_URL + url, {
      withCredentials: true,
    });
  }

  public post$(url: string, req: any): Observable<any> {
    return this.http.post(this.BASE_URL + url, req, {
      withCredentials: true,
    });
  }
}
