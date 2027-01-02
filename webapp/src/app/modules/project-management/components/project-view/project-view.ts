import { Component, signal, WritableSignal } from '@angular/core';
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
  public readonly $isPopupOpen: WritableSignal<boolean> = signal(false);

  constructor(projectService: ProjectService) {
    this.projects$ = projectService.getProjects$().pipe(map((response) => response.projects ?? []));
  }

  protected setIsPopupOpen(isPopupOpen: boolean): void {
    this.$isPopupOpen.set(isPopupOpen);
  }
}
