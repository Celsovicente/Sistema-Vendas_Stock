import { Component } from "@angular/core";
import { RouterLink, RouterLinkActive } from "@angular/router";

@Component({
    selector: 'app-sidebar',
    standalone: true,
    imports: [RouterLink, RouterLinkActive],
    templateUrl: './sidebar.component.html',
    styleUrl: './sidebar.component.css'
})

export class SidebarComponent{
    stockLinks = [
    { name: 'Dashboard', path: '/stock/dashboard' },
    { name: 'Produtos', path: '/stock/produtos' },
    { name: 'Categorias', path: '/stock/categorias' },
    { name: 'Movimentos', path: '/stock/movimentos' },
    { name: 'Relatórios', path: '/stock/relatorios' }
  ];

  salesLinks = [
    { name: 'Dashboard', path: '/vendas/dashboard' },
    { name: 'Clientes', path: '/vendas/clientes' },
    { name: 'Nova Venda', path: '/vendas/nova' },
    { name: 'Histórico', path: '/vendas/historico' },
    { name: 'Comprovativos', path: '/vendas/comprovativos' }
  ];
}
