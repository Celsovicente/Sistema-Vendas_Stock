import { Component, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { SidebarComponent } from "./Layout/Sidebar/sidebar.component";
import { HeaderComponent } from "./Layout/Header/header.component";
import { FooterComponent } from "./Layout/Footer/footer.component";


@Component({
  imports: [RouterOutlet, SidebarComponent, HeaderComponent, FooterComponent],
  selector: 'app-root',
  styleUrl: './app.css',
  templateUrl: './app.html',
})
export class App {
  protected readonly title = signal('frontend-angular');
}
