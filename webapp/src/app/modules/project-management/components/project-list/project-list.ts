import { Component, input } from '@angular/core';
import { ProjectBean } from '../../../manelog-common/beans/project/project.bean';

@Component({
  selector: 'app-project-list',
  standalone: false,
  styleUrl: './project-list.scss',
  templateUrl: './project-list.html',
})
export class ProjectList {
  public readonly $projects = input.required<ProjectBean[]>({alias: "projects"})
}
