<<<<<<< HEAD
# Sistema Integrado de Gestão de Vendas e Stock — Frontend Angular

Este pacote contém **10 telas separadas**, organizadas em componentes Angular independentes:
- Stock: Dashboard, Produtos, Categorias, Movimentos de Stock e Relatórios.
- Vendas: Dashboard, Clientes, Nova Venda, Histórico de Vendas e Comprovativo.

## Importante
Este é o frontend demonstrativo. Os dados são fictícios e estão guardados temporariamente nos componentes. Ainda não existe ligação aos backends Spring Boot nem ao MongoDB. A integração será feita depois, através de serviços Angular e APIs REST.

## 1. Como colocar no teu projecto Angular

1. Faz uma cópia de segurança da pasta `src/app` do teu projecto.
2. Extrai este ZIP.
3. Copia a pasta `src/app` deste pacote para a raiz do teu projecto Angular, substituindo a pasta `src/app` existente.
4. Copia também `src/styles.css` para o teu projecto.
5. Abre o terminal na pasta principal do projecto Angular.
6. Executa:

   ```bash
   npm install
   ng serve -o
   ```

7. Abre `http://localhost:4200` se o navegador não abrir automaticamente.

> O código usa componentes standalone e o sistema de rotas do Angular. Não precisas de instalar Font Awesome, Lucide ou outra biblioteca de ícones: os ícones são caracteres simples para evitar dependências adicionais.

## 2. Navegação entre as dez telas

O menu lateral contém duas áreas:
- **Stock**: `/stock/dashboard`, `/stock/produtos`, `/stock/categorias`, `/stock/movimentos`, `/stock/relatorios`.
- **Vendas**: `/vendas/dashboard`, `/vendas/clientes`, `/vendas/nova`, `/vendas/historico`, `/vendas/comprovativo`.

Cada endereço abre um componente diferente. O `RouterOutlet` em `app.component.html` é o espaço onde o Angular apresenta a tela seleccionada.

## 3. Explicação da organização

```text
src/
├── app/
│   ├── app.component.ts       # Componente principal: estrutura geral
│   ├── app.component.html     # Menu lateral, cabeçalho e RouterOutlet
│   ├── app.component.css      # Estilos da estrutura geral
│   ├── app.routes.ts          # Liga endereços às dez telas
│   └── pages/
│       ├── stock-dashboard/
│       ├── produtos/
│       ├── categorias/
│       ├── movimentos-stock/
│       ├── relatorios-stock/
│       ├── vendas-dashboard/
│       ├── clientes/
│       ├── nova-venda/
│       ├── historico-vendas/
│       └── comprovativo/
└── styles.css                 # Estilos globais
```

Cada pasta dentro de `pages` tem três ficheiros:
- `.ts`: lógica do componente e dados apresentados.
- `.html`: estrutura visual da tela.
- `.css`: aparência específica da tela.

## 4. Conceitos Angular utilizados

### Componentes standalone
Cada tela é um componente independente. `standalone: true` significa que o componente não precisa de ser declarado num `NgModule`.

### Rotas
O ficheiro `app.routes.ts` associa um caminho, por exemplo `/stock/produtos`, ao componente `ProdutosComponent`.

### RouterOutlet
É o espaço reservado onde o Angular coloca o componente correspondente à rota actual.

### RouterLink e RouterLinkActive
`routerLink` navega entre telas sem recarregar toda a página. `routerLinkActive` aplica uma classe ao link que corresponde à rota activa.

### Interpolação
Expressões como `{{ produto.nome }}` apresentam no HTML valores definidos no TypeScript.

### *ngFor / @for
Os dados das tabelas são percorridos para criar linhas. Neste pacote usa-se `@for`, a sintaxe moderna de controlo de fluxo do Angular.

### Eventos
`(click)="..."` executa uma função TypeScript quando o utilizador clica num botão.

### FormsModule
A tela Nova Venda utiliza `[(ngModel)]` para ligar campos do formulário às propriedades TypeScript.

## 5. Como funciona a separação Stock/Vendas

A separação é lógica e visual no frontend:
- As cinco telas de Stock apresentam funcionalidades de inventário.
- As cinco telas de Vendas apresentam funcionalidades comerciais.

A separação dos serviços no backend será feita com duas aplicações Spring Boot independentes. O frontend Angular será único e consumirá as APIs dos dois backends.

## 6. Próximas etapas

1. Confirmar que as dez rotas abrem correctamente.
2. Criar os modelos TypeScript (`Produto`, `Categoria`, `Cliente`, `Venda`).
3. Criar serviços Angular para consumir as APIs.
4. Substituir os dados fictícios por respostas reais dos backends.
5. Tratar erros de rede, validação e estados de carregamento.
=======
# Sistema-Vendas_Stock
Sistema para a cadeira de SDP2
>>>>>>> 907d1fc9919d47c82ec5f8dfb80fc50a9e9502cc
