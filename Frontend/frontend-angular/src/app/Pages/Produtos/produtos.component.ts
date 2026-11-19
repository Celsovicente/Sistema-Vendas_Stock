import { Component } from "@angular/core";
import { PageTitleComponent } from "../../Shared/page-title/page_title.component";

@Component({
    selector: 'app-produtos',
    standalone: true,
    imports: [PageTitleComponent],
    templateUrl: './produtos.component.html',
    styleUrl: './produtos.component.css'
})

export class ProdutoComponent{

}