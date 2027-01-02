import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ProjectView } from './components/project-view/project-view';
import { ProjectList } from './components/project-list/project-list';
import { NewProjectPopup } from './components/new-project-popup/new-project-popup';
import { ManelogCommonModule } from '../manelog-common/manelog-common-module';

@NgModule({
  declarations: [ProjectView, ProjectList, NewProjectPopup],
  imports: [CommonModule, ManelogCommonModule],
})
export class ProjectManagementModule {}
