import { Component } from '@angular/core';
import { ProjectBean } from '../../../manelog-common/beans/project/project.bean';
import { ProjectService } from '../../../manelog-common/services/project.service';
import { map, Observable } from 'rxjs';

@Component({
  selector: 'app-project-view',
  standalone: false,
  styleUrl: './project-view.scss',
  templateUrl: './project-view.html',
})
export class ProjectView {
  public readonly projects$: Observable<ProjectBean[]>;

  constructor(projectService: ProjectService) {
    this.projects$ = projectService.getProjects$().pipe(
      map(response => response.projects ?? []),
    );
  }
}
