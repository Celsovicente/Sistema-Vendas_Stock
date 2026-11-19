import { Component, Input } from '@angular/core';

@Component({
  selector: 'app-page-title',
  standalone: true,
  template: `
    <div class="page-title">
      <div>
        <p>{{ section }}</p>
        <h1>{{ title }}</h1>
        <span>{{ description }}</span>
      </div>
      <ng-content></ng-content>
    </div>
  `,
  styles: [`
    .page-title { display: flex; justify-content: space-between; align-items: center; gap: 16px; margin-bottom: 24px; }
    p { margin: 0 0 7px; color: #3978e8; font-size: 10px; font-weight: bold; text-transform: uppercase; }
    h1 { margin: 0; font-size: 25px; }
    span { display: block; margin-top: 7px; color: #748196; font-size: 12px; }
  `]
})
export class PageTitleComponent {
  @Input() section = '';
  @Input() title = '';
  @Input() description = '';
}
