import { Component } from "@angular/core";
import { PageTitleComponent } from "../../Shared/page-title/page_title.component";

@Component({
    selector: 'app-stock-dashboard',
    standalone: true,
    imports: [PageTitleComponent],
    templateUrl: './stock_dashboard.component.html',
    styleUrl: './stock_dashboard.component.css',
})

export class StockDashboardComponent{

}