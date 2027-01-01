import { Component, OnInit } from '@angular/core';
import 'material-symbols';
import { NavigationService } from './modules/navigation/services/navigation-service';
import { IconColor } from './modules/manelog-common/enums/icon-color.enum';

@Component({
  selector: 'app-root',
  styleUrl: './app.scss',
  templateUrl: './app.html',
  standalone: false,
})
export class App implements OnInit {
  constructor(protected readonly navigationService: NavigationService) {}
  ngOnInit(): void {
    const root = document.documentElement;
    Object.entries(IconColor).forEach(([key, value]) => {
      root.style.setProperty(`--color-${key.toLowerCase()}`, value);
    });
  }
}
