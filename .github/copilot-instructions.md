# Instrucoes de Projeto para Agentes

Estas instrucoes sao obrigatorias para qualquer atividade de analise, implementacao, revisao ou refatoracao neste repositorio.

## Leitura obrigatoria no inicio de cada tarefa

Antes de propor mudancas ou escrever codigo, o agente deve:

1. Ler as ADRs em `adrs/` para entender decisoes arquiteturais vigentes.
2. Ler a spec da feature em `specs/features/<feature-key>/spec.md`, quando existir.
3. Ler deltas da feature em `specs/features/<feature-key>/deltas/`, quando houver.

Se nao existir spec para uma feature nova, o agente deve propor/criar primeiro a spec conforme ADR 0005.

## Ordem de precedencia documental

Em caso de conflito, seguir esta ordem:

1. ADR mais recente aplicavel ao tema.
2. Spec da feature.
3. Delta mais recente da feature.
4. Convencoes gerais de codigo.

## Mapeamento minimo em toda resposta tecnica

Ao sugerir alteracoes, o agente deve explicitar:

- qual ADR foi considerada;
- qual spec/delta foi considerada;
- quais cenarios de teste foram impactados.

## Regras de implementacao alinhadas ao projeto

- Respeitar Arquitetura Hexagonal (ADR 0001).
- Respeitar principios SOLID (ADR 0002).
- Seguir Spec-Driven Design (ADR 0004).
- Seguir organizacao de specs por feature (ADR 0005).

## Pull Requests

Toda alteracao funcional deve referenciar explicitamente:

- `adrs/` relevantes;
- `specs/features/<feature-key>/spec.md`;
- deltas aplicaveis em `specs/features/<feature-key>/deltas/`.
