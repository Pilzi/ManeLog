import { Component, output } from '@angular/core';

@Component({
  selector: 'app-popup',
  standalone: false,
  styleUrl: './popup.scss',
  templateUrl: './popup.html',
})
export class Popup {
  public readonly clickedOutside = output<void>();

  protected hidePopup() {
    this.clickedOutside.emit();
  }
}
