# ADR 0005: Modelo e Diretorio de Specs por Feature

- Status: Accepted
- Date: 2026-03-09
- Deciders: Time de arquitetura e manutencao do projeto
- Consulted: Time de backend
- Informed: Stakeholders tecnicos do produto

## Contexto

A ADR 0004 oficializou a adocao de Spec-Driven Design com OpenSpec no projeto. Como proximo passo, e necessario padronizar onde as specs devem ficar no repositorio e qual modelo minimo deve ser seguido.

Sem essa definicao, tende a ocorrer:

- specs espalhadas em locais diferentes;
- formatos inconsistentes entre features;
- dificuldade de localizar requisitos e deltas durante revisao de PR;
- baixa rastreabilidade entre spec, implementacao e testes.

## Drivers de decisao

- Centralizar e facilitar descoberta das specs no repositorio.
- Garantir consistencia de conteudo entre features.
- Melhorar review com base em requisitos e cenarios.
- Permitir evolucao incremental por deltas sem perder historico.

## Decisao

Adotar um diretorio unico de specs no repositorio, organizado por feature, com modelo minimo obrigatorio para `spec.md`.

## Estrutura de diretorios definida

A organizacao oficial passa a ser:

```text
specs/
  features/
    <feature-key>/
      spec.md
      deltas/
        YYYYMMDD-descricao-curta.md
```

## Regras de organizacao por feature

- Cada feature deve ter um diretorio proprio em `specs/features/<feature-key>/`.
- O arquivo principal da feature deve ser `spec.md`.
- Mudancas de requisito apos a criacao inicial devem ser registradas em `deltas/`.
- Nao criar spec de multiplas features no mesmo diretorio.

## Convencoes de nomenclatura

- `feature-key` em kebab-case, curto e sem termos ambiguos.
- Nome de delta em formato `YYYYMMDD-descricao-curta.md`.
- Evitar abreviacoes que prejudiquem entendimento do dominio.

## Modelo minimo obrigatorio de `spec.md`

Todo `spec.md` deve conter, no minimo, as secoes abaixo:

1. `# Feature: <nome da feature>`
2. `## Objetivo`
3. `## Requisitos` (linguagem verificavel, ex.: "O sistema SHALL ...")
4. `## Cenarios` (formato GIVEN/WHEN/THEN)
5. `## Criterios de aceite`
6. `## Impacto arquitetural` (portas, casos de uso, adaptadores, dados)
7. `## Rastreabilidade` (link para PRs, testes e ADRs relacionadas)

## Modelo minimo de delta

Cada arquivo em `deltas/` deve conter:

- contexto da mudanca;
- requisitos adicionados/alterados/removidos;
- cenarios impactados;
- impacto esperado em codigo e testes;
- referencia para PR correspondente.

## Regras de integracao com o fluxo de desenvolvimento

- Toda feature nova deve nascer com `spec.md` antes da implementacao.
- Toda alteracao funcional relevante em feature existente deve registrar delta.
- PR funcional deve referenciar a feature (`specs/features/<feature-key>/spec.md`) e, quando aplicavel, o delta.
- Testes devem cobrir ao menos os cenarios principais definidos na spec/delta.

## Opcoes consideradas

1. Manter specs no mesmo diretorio das ADRs
2. Organizar specs por modulo tecnico (domain/application/adapter)
3. Organizar specs por feature em diretorio dedicado (escolhida)

## Analise das opcoes

### 1. Specs junto de ADRs

- Pro: centralizacao de artefatos textuais em uma pasta.
- Contra: mistura documentos de governanca arquitetural com especificacoes de produto.
- Contra: dificulta navegacao por feature.

### 2. Specs por modulo tecnico

- Pro: proximidade com estrutura de codigo.
- Contra: reforca visao tecnica em vez de visao de capacidade de negocio.
- Contra: uma unica feature pode atravessar varios modulos, fragmentando contexto.

### 3. Specs por feature

- Pro: organiza requisitos por capacidade de negocio.
- Pro: facilita rastreabilidade ponta a ponta (spec -> codigo -> teste -> PR).
- Pro: reduz ambiguidade e melhora onboarding.
- Contra: exige disciplina para manter `feature-key` estavel ao longo do tempo.

## Consequencias

### Positivas

- Local unico e previsivel para encontrar specs.
- Padrao consistente de escrita e revisao por feature.
- Melhor auditabilidade das mudancas funcionais.

### Negativas

- Esforco inicial para criar estrutura e adaptar fluxo dos PRs.
- Necessidade de governanca para evitar duplicidade de features.

### Neutras

- A estrutura pode ser evoluida por nova ADR sem invalidar historico ja versionado.

## Plano de adocao

1. Criar diretorio base `specs/features/` no repositorio.
2. Publicar template padrao de `spec.md` e de delta.
3. Exigir referencia de spec/delta no checklist de PR funcional.
4. Revisar aderencia apos o primeiro ciclo de features implementadas.

## Criterios de conformidade para PR

- Feature nova possui `specs/features/<feature-key>/spec.md`.
- Mudanca funcional relevante em feature existente possui registro em `deltas/`.
- PR referencia os caminhos de spec/delta afetados.
- Testes cobrem cenarios principais definidos na documentacao.

## Relacao com ADRs existentes

- Detalha a operacionalizacao da `adrs/0004-adocao-spec-driven-design.md`.
- Mantem alinhamento com o modelo de ADR definido em `adrs/0003-modelo-de-adr-adotado.md`.
- Mantem coerencia arquitetural com `adrs/0001-arquitetura-hexagonal.md` e `adrs/0002-adocao-principios-solid.md`.

## Referencias

- OpenSpec: https://openspec.dev/
- Repositorio OpenSpec: https://github.com/Fission-AI/OpenSpec/
- MADR (Markdown Architectural Decision Records)
