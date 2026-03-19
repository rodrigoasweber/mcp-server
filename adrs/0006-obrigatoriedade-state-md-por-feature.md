# ADR 0006: Obrigatoriedade de state.md por Feature

- Status: Accepted
- Date: 2026-03-10
- Deciders: Time de arquitetura e manutencao do projeto
- Consulted: Time de backend
- Informed: Stakeholders tecnicos do produto

## Contexto

Com a adocao de Spec-Driven Design (ADR 0004) e com a padronizacao de specs por feature (ADR 0005), o projeto passou a ter uma base clara para definir requisitos e evolucoes por delta.

Mesmo com essa organizacao, ainda existe lacuna sobre o estado de implementacao de cada feature:

- nao ha um artefato unico e obrigatorio informando o que ja foi implementado;
- reviews podem depender de leitura manual de codigo e historico de PR;
- a rastreabilidade entre requisito documentado e entrega efetiva fica mais custosa.

## Drivers de decisao

- Tornar explicito o status de implementacao por feature.
- Melhorar rastreabilidade entre spec, deltas e codigo entregue.
- Reduzir ambiguidade em revisoes e handoff entre times.
- Padronizar evidencias de implementacao no proprio repositorio.

## Decisao

Passa a ser obrigatorio manter um arquivo `state.md` em toda feature dentro de `specs/features/<feature-key>/`, registrando o status de implementacao da `spec.md` e de todos os deltas da feature.

Tambem passa a ser obrigatorio atualizar o `state.md` ao final de cada implementacao de requisito derivado de `spec.md` ou de qualquer arquivo em `deltas/`.

## Estrutura obrigatoria por feature

A estrutura oficial por feature passa a incluir:

```text
specs/
  features/
    <feature-key>/
      spec.md
      state.md
      deltas/
        YYYYMMDD-descricao-curta.md
```

## Modelo minimo obrigatorio de `state.md`

Todo `state.md` deve conter, no minimo:

1. `# Estado de Implementacao: <feature-key>`
2. `## Spec base`
- caminho da spec base;
- status (`nao iniciado`, `em andamento`, `implementado`);
- evidencia (PR, commit, testes relevantes);
- data da ultima atualizacao.
3. `## Deltas`
- lista de deltas ja existentes;
- para cada delta: status, evidencia, data da ultima atualizacao.
4. `## Resumo`
- total de itens implementados vs pendentes.

## Regra de atualizacao obrigatoria

Sempre que uma implementacao de `spec.md` ou de delta for concluida, o mesmo ciclo de trabalho deve incluir atualizacao do `state.md`, marcando o item como implementado e registrando evidencias minimas.

Sem essa atualizacao, a implementacao e considerada incompleta do ponto de vista de governanca documental.

## Regras de integracao com o fluxo de desenvolvimento

- Feature nova deve conter `spec.md` e `state.md` antes da implementacao.
- Toda implementacao funcional deve atualizar `state.md` ao finalizar.
- PR funcional deve referenciar `spec.md`, delta(s) aplicavel(is) e `state.md`.
- Reviews devem validar consistencia entre codigo, testes e status declarado em `state.md`.

## Opcoes consideradas

1. Manter controle de status apenas em descricao de PR
2. Usar planilha externa de acompanhamento
3. Tornar `state.md` obrigatorio por feature no proprio repositorio (escolhida)

## Analise das opcoes

### 1. Status apenas em PR

- Pro: baixo esforco inicial.
- Contra: informacao dispersa e menos duravel para consultas futuras.

### 2. Planilha externa

- Pro: visao consolidada entre features.
- Contra: risco de divergencia com o repositorio e dependencia de ferramenta externa.

### 3. `state.md` versionado junto da feature

- Pro: rastreabilidade local, versionada e auditavel.
- Pro: reduz atrito de revisao, pois status e evidencias estao no contexto da feature.
- Contra: exige disciplina para atualizacao ao final de cada implementacao.

## Consequencias

### Positivas

- Visibilidade explicita do que ja foi implementado por feature.
- Melhor alinhamento entre requisitos, deltas, codigo e testes.
- Reducao de ambiguidade em revisoes tecnicas.

### Negativas

- Aumento de overhead documental por entrega.
- Necessidade de validacao adicional em PR.

### Neutras

- O modelo de `state.md` pode evoluir por nova ADR sem perder historico.

## Plano de adocao

1. Atualizar template de feature para incluir `state.md`.
2. Exigir `state.md` no checklist de PR funcional.
3. Adequar features ja existentes criando `state.md` inicial com status atual.
4. Revisar aderencia apos um ciclo de entregas.

## Criterios de conformidade para PR

- Feature possui `spec.md` e `state.md`.
- `state.md` lista spec base e deltas da feature.
- Itens implementados no PR estao marcados e com evidencia minima no `state.md`.
- Testes cobrem os cenarios principais correspondentes aos itens marcados como implementados.

## Relacao com ADRs existentes

- Complementa `adrs/0004-adocao-spec-driven-design.md` com governanca de estado de implementacao.
- Estende `adrs/0005-modelo-e-diretorio-de-specs-por-feature.md` adicionando `state.md` como artefato obrigatorio.
- Mantem alinhamento com o modelo de ADR definido em `adrs/0003-modelo-de-adr-adotado.md`.

## Referencias

- `adrs/0003-modelo-de-adr-adotado.md`
- `adrs/0004-adocao-spec-driven-design.md`
- `adrs/0005-modelo-e-diretorio-de-specs-por-feature.md`
