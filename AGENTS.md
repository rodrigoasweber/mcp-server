# AGENTS.md

## Objetivo

Padronizar o comportamento de agentes que interagem com este repositorio, garantindo alinhamento com ADRs e specs.

## Checklist obrigatorio de contexto

Antes de qualquer mudanca de codigo:

1. Ler `adrs/` e identificar ADRs aplicaveis.
2. Ler a spec da feature em `specs/features/<feature-key>/spec.md`.
3. Ler deltas da feature em `specs/features/<feature-key>/deltas/`.

Se a tarefa for de feature nova sem spec, criar primeiro a spec com base em `adrs/0005-modelo-e-diretorio-de-specs-por-feature.md`.

## Regras de decisao

- Nunca contrariar ADR `Accepted` sem nova ADR.
- Tratar spec como fonte de verdade funcional da feature.
- Tratar delta como evolucao da spec base.

## Convencoes de saida do agente

Para toda proposta tecnica, indicar:

- ADRs consultadas;
- spec/delta consultados;
- impacto em testes.

## Referencias principais do repositorio

- `adrs/0001-arquitetura-hexagonal.md`
- `adrs/0002-adocao-principios-solid.md`
- `adrs/0003-modelo-de-adr-adotado.md`
- `adrs/0004-adocao-spec-driven-design.md`
- `adrs/0005-modelo-e-diretorio-de-specs-por-feature.md`
