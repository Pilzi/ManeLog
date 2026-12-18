import { Component } from '@angular/core';
import 'material-symbols';
import { NavigationService } from './modules/navigation/services/navigation-service';

@Component({
  selector: 'app-root',
  styleUrl: './app.scss',
  templateUrl: './app.html',
  standalone: false,
})
export class App {
  constructor(protected readonly navigationService: NavigationService) {}
}
