import { Component, output } from '@angular/core';
import { ManeLogUserBean } from '../../../manelog-common/beans/mane-log-user.bean';
import { InputTypeEnum } from '../../../manelog-common/enums/input-type.enum';
import { FormControl } from '@angular/forms';
import {
  FOCUS_TIME_PATTERN,
  PROJECT_COLOR_OPTIONS,
  PROJECT_FOCUS_TIME_OPTIONS,
  PROJECT_WEEKLY_GOAL_OPTIONS,
  WEEKLY_GOAL_PATTERN,
} from '../../contants/projects-list.constants';

@Component({
  selector: 'app-new-project-popup',
  standalone: false,
  styleUrl: './new-project-popup.scss',
  templateUrl: './new-project-popup.html',
})
export class NewProjectPopup {
  protected readonly PROJECT_FOCUS_TIME_OPTIONS = PROJECT_FOCUS_TIME_OPTIONS;
  protected readonly FOCUS_TIME_PATTERN = FOCUS_TIME_PATTERN;
  protected readonly PROJECT_COLOR_OPTIONS = PROJECT_COLOR_OPTIONS;
  protected readonly PROJECT_WEEKLY_GOAL_OPTIONS = PROJECT_WEEKLY_GOAL_OPTIONS;

  protected readonly WEEKLY_GOAL_PATTERN = WEEKLY_GOAL_PATTERN;

  protected readonly InputTypeEnum = InputTypeEnum;
  public readonly name = new FormControl('');

  public readonly clickedOutside = output<void>();

  public readonly addNewUser = output<ManeLogUserBean>();

  protected hidePopup() {
    this.clickedOutside.emit();
  }
}
