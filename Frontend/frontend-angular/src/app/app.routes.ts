import { Routes } from '@angular/router';

import { CategoriasComponent } from './Pages/Categories/categorias.component';
import { ClientesComponent } from './Pages/Clientes/clientes.component';
import { ComprovativosComponent } from './Pages/Comprovativo/comprovativo.component';
import { HistoricosComponent } from './Pages/HistoricoVendas/historico.component';
import { MovimentosStockComponent } from './Pages/MovimentosStock/movimento.component';
import { NovaVendaComponent } from './Pages/NovaVenda/nova_venda.component';
import { ProdutoComponent } from './Pages/Produtos/produtos.component';
import { RelatorioStockComponent } from './Pages/RelatorioStock/relatorio_stock.component';
import { StockDashboardComponent } from './Pages/StockDashboard/stock_dashboard.component';
import { VendasDashboardComponent } from './Pages/VendasDashboard/vendas_dashboard.component';


export const routes: Routes = [
    { path: '', redirectTo: 'stock/dashboard', pathMatch: 'full' },
    { path: 'stock/dashboard', component: StockDashboardComponent },
    { path: 'stock/produtos', component: ProdutoComponent },
    { path: 'stock/categorias', component:CategoriasComponent },
    { path: 'stock/movimentos', component: MovimentosStockComponent },
    { path: 'stock/relatorios', component: RelatorioStockComponent },

    { path: 'vendas/dasboard', component: VendasDashboardComponent },
    { path: 'vendas/clientes', component: ClientesComponent },
    { path: 'vendas/nova', component: NovaVendaComponent },
    { path: 'vendas/historico', component: VendasDashboardComponent },
    { path: 'vendas/comprovativos' , component:  ComprovativosComponent },
    
    { path: '**', redirectTo: 'stock/dashboard' }
];
