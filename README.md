# Gerenciamento Financeiro

# Gerenciamento Financeiro

Aplicação desktop em Java para organizar receitas, despesas, cartões
de crédito e metas financeiras.

> **Status:** projeto em desenvolvimento. As funcionalidades descritas
> abaixo representam o escopo planejado e ainda estão sendo implementadas.

## Sobre o projeto

O Gerenciamento Financeiro está sendo desenvolvido para permitir o
acompanhamento de informações financeiras por mês e ano, reunindo
registros, cálculos e visualizações em uma aplicação local.

## Funcionalidades planejadas

### Receitas e despesas

- Cadastro, consulta, edição e exclusão de registros.
- Controle de salários recebidos e previstos.
- Organização de despesas fixas e variáveis.
- Visualização de valores pagos e pendentes.
- Cálculo do saldo mensal.

### Cartões de crédito

- Cadastro e gerenciamento de cartões.
- Registro de compras parceladas.
- Acompanhamento das parcelas e do valor restante.
- Consulta de faturas por mês.

### Metas financeiras

- Cadastro de objetivos personalizados.
- Definição de um valor final e de um prazo.
- Acompanhamento do valor acumulado.
- Cálculo do valor necessário para alcançar uma meta.

### Indicadores e projeções

- Visualização das informações por mês e ano.
- Gráficos de receitas e despesas.
- Projeção de gastos anuais.
- Atualização dos indicadores após alterações nos registros.

## Tecnologias

| Tecnologia | Utilização |
|---|---|
| Java | Desenvolvimento da aplicação |
| JavaFX | Interface gráfica planejada |
| JSON | Armazenamento local planejado |
| Git e GitHub | Versionamento do projeto |

## Estrutura do projeto

```text
src/
├── controller/    # Comunicação entre interface e serviços
├── model/         # Classes que representam os dados
├── repository/    # Leitura e gravação dos dados
├── service/       # Regras e cálculos do sistema
├── util/          # Funcionalidades auxiliares
├── view/          # Interface da aplicação
└── Main.java      # Ponto de entrada
```

A estrutura pode mudar conforme o projeto evoluir.

## Armazenamento

O aplicativo deverá armazenar os dados localmente em arquivos JSON,
sem utilizar um banco de dados. A persistência ainda será implementada.

## Plataformas previstas

- Windows
- Linux

## Estado atual

O projeto está na fase inicial de modelagem das classes. A interface
gráfica, a persistência e as demais funcionalidades ainda precisam
ser desenvolvidas e integradas.