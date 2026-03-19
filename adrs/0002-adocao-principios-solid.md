# ADR 0002: Adocao dos Principios SOLID no Projeto MCP

- Status: Accepted
- Date: 2026-03-09
- Deciders: Time de arquitetura e manutencao do projeto
- Consulted: Time de backend
- Informed: Stakeholders tecnicos do produto

## Contexto

Com a adocao da Arquitetura Hexagonal (ADR 0001), o projeto precisa de um conjunto de principios de design para orientar implementacao de classes, interfaces e relacoes de dependencia no dia a dia.

Sem diretrizes objetivas, e comum ocorrer:

- classes com responsabilidade excessiva;
- acoplamento forte entre regras de negocio e detalhes de implementacao;
- uso inadequado de heranca;
- interfaces grandes e pouco coesas;
- dificuldade de testes unitarios e de evolucao segura.

## Drivers de decisao

- Aumentar coesao e reduzir acoplamento.
- Tornar mudancas locais e previsiveis.
- Melhorar testabilidade e manutencao no longo prazo.
- Alinhar design de codigo com portas/adaptadores definidos na ADR 0001.

## Decisao

Adotar os principios SOLID como guia oficial de design orientado a objetos no projeto.

## Diretrizes de aplicacao por principio

### S - Single Responsibility Principle (SRP)

- Cada classe deve ter um unico motivo de mudanca.
- Casos de uso devem orquestrar fluxo, sem conter detalhes de transporte ou persistencia.
- Adaptadores devem focar em traducao de protocolo e delegacao para portas/casos de uso.

### O - Open/Closed Principle (OCP)

- Comportamentos novos devem ser adicionados por extensao, evitando alteracoes em fluxos estaveis.
- Preferir estrategias, polimorfismo e composicao em vez de condicionais extensivas.
- Regras de negocio devem depender de abstracoes para permitir novas implementacoes.

### L - Liskov Substitution Principle (LSP)

- Subtipos devem ser substituiveis sem quebrar contratos esperados.
- Evitar herancas onde o subtipo exige pre-condicoes mais fortes ou viola invariantes.
- Quando necessario, preferir interfaces pequenas e composicao.

### I - Interface Segregation Principle (ISP)

- Interfaces devem ser especificas por caso de uso/cliente.
- Portas nao devem expor operacoes que um adaptador nao precisa implementar.
- Evitar interfaces "deus" com multiplas responsabilidades.

### D - Dependency Inversion Principle (DIP)

- Modulos de alto nivel nao dependem de modulos de baixo nivel; ambos dependem de abstracoes.
- Camada de aplicacao depende de portas (`domain.port.in` e `domain.port.out`), nao de classes concretas.
- Inversao de dependencia deve ser feita por injecao de dependencias na configuracao.

## Regras praticas para o projeto

- Nao injetar `Repository`, clients HTTP ou SDK externo diretamente em classes de dominio.
- Controllers/handlers nao executam regra de negocio; apenas validam, mapeiam e delegam.
- Um caso de uso deve ter foco claro em uma capacidade de negocio.
- Quando uma interface crescer sem coesao, ela deve ser quebrada em interfaces menores.
- Heranca so deve ser usada quando houver relacao "is-a" valida e substituicao segura.

## Opcoes consideradas

1. Nao formalizar principios de design
2. Formalizar apenas guias de estilo/codificacao
3. Formalizar SOLID como padrao oficial (escolhida)

## Analise das opcoes

### 1. Nao formalizar principios de design

- Pro: menor esforco inicial.
- Contra: aumenta divergencia de implementacao entre contribuidores.
- Contra: maior risco de degradacao arquitetural ao longo do tempo.

### 2. Formalizar apenas guias de estilo/codificacao

- Pro: melhora consistencia superficial.
- Contra: nao resolve problemas de design e dependencia entre modulos.

### 3. Formalizar SOLID como padrao oficial

- Pro: fornece criterios objetivos para design, review e refatoracao.
- Pro: melhora alinhamento com Arquitetura Hexagonal.
- Contra: exige disciplina e maturidade tecnica nas revisoes.

## Consequencias

### Positivas

- Codigo mais modular, testavel e extensivel.
- Menor impacto de mudancas em funcionalidades existentes.
- Revisoes de PR mais objetivas com base em principios claros.

### Negativas

- Possivel aumento de classes/abstracoes no curto prazo.
- Necessidade de treinamento e calibracao continua do time.

### Neutras

- Nem toda classe precisa de interface; abstracoes devem surgir por necessidade real.

## Plano de adocao

1. Incluir checklist SOLID no template de PR.
2. Aplicar SOLID em novas funcionalidades por padrao.
3. Refatorar trechos legados de forma incremental (boy scout rule).
4. Revisar periodicamente hotspots de acoplamento e baixa coesao.

## Criterios de conformidade para PR

- Classe alterada possui responsabilidade clara e delimitada.
- Caso de uso depende de abstracao, nao de implementacao concreta.
- Interfaces expostas estao coesas e sem metodos nao utilizados pelos clientes.
- Nao ha regra de negocio em controller/handler/adaptador de entrada.
- Alteracoes incluem testes cobrindo comportamento principal afetado.

## Relacao com ADRs existentes

- Complementa `adrs/0001-arquitetura-hexagonal.md` ao detalhar criterios de design orientado a objetos dentro das camadas e entre portas/adaptadores.

## Referencias

- Robert C. Martin, *Agile Software Development: Principles, Patterns, and Practices*
- Martin Fowler, *Refactoring* e catalogo de code smells
- Thoughtworks Technology Radar (praticas de design e arquitetura evolutiva)
