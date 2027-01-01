import { HttpService } from './http.service';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { ProjectsResponse } from '../beans/project/projects-response.bean';

@Injectable({ providedIn: 'root' })
export class ProjectService {
  private readonly PROJECT_CONTROLLER_URL = '/project';

  constructor(private readonly httpService: HttpService) {}

  public getProjects$(): Observable<ProjectsResponse> {
    return this.httpService.get$(this.PROJECT_CONTROLLER_URL);
  }
}
