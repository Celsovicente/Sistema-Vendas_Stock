import { Component } from "@angular/core";
import { PageTitleComponent } from "../../Shared/page-title/page_title.component";


@Component({
    selector: 'app-categorias',
    standalone: true,
    imports: [PageTitleComponent],
    templateUrl: './categorias.component.html',
    styleUrl: './categorias.component.css'
})

export class CategoriasComponent{
}