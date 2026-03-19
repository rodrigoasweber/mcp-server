# ADR 0003: Modelo de ADR Adotado pelo Projeto

- Status: Accepted
- Date: 2026-03-09
- Deciders: Time de arquitetura e manutencao do projeto
- Consulted: Time de backend
- Informed: Stakeholders tecnicos do produto

## Contexto

Com a criacao das ADRs 0001 e 0002, o projeto passou a registrar decisoes arquiteturais de forma estruturada. Para manter consistencia, rastreabilidade e leitura facil ao longo do tempo, e necessario formalizar o modelo de ADR que deve ser utilizado em todo novo registro.

Sem padrao definido, surgem riscos de:

- documentos incompletos ou com secoes diferentes;
- dificuldade de comparacao entre decisoes;
- baixa auditabilidade de contexto, trade-offs e consequencias;
- divergencia de nomenclatura e status.

## Drivers de decisao

- Garantir consistencia documental entre ADRs.
- Facilitar revisao tecnica e historico de decisoes.
- Tornar claro o racional de arquitetura para novos membros.
- Permitir evolucao das decisoes com governanca simples.

## Decisao

Adotar oficialmente o modelo **MADR (Markdown Architectural Decision Records), em versao atualizada**, com adaptacao leve para o contexto do projeto.

## Modelo padrao obrigatorio

Toda nova ADR deve conter, no minimo, as seguintes secoes:

1. Titulo com identificador numerico (`ADR XXXX: ...`)
2. Metadados iniciais:
- `Status`
- `Date`
- `Deciders`
- `Consulted` (quando aplicavel)
- `Informed` (quando aplicavel)
3. `Contexto`
4. `Drivers de decisao`
5. `Decisao`
6. `Opcoes consideradas`
7. `Analise das opcoes`
8. `Consequencias`:
- positivas
- negativas
- neutras (quando fizer sentido)
9. `Plano de adocao` (quando aplicavel)
10. `Criterios de conformidade` (quando aplicavel)
11. `Relacao com ADRs existentes` (quando houver)
12. `Referencias`

## Convencoes de nomenclatura e organizacao

- Diretorio oficial: `adrs/`.
- Nome de arquivo: `NNNN-descricao-curta-kebab-case.md`.
- Numeracao sequencial, sem reutilizar numeros removidos.
- Idioma padrao: portugues tecnico, com termos consagrados em ingles quando necessario.
- Texto objetivo, orientado a decisao e consequencias.

## Convencoes de status

Valores permitidos para `Status`:

- `Proposed`: em discussao, ainda nao aprovado.
- `Accepted`: aprovado e vigente.
- `Superseded`: substituido por ADR mais recente.
- `Deprecated`: ainda existente para historico, mas nao recomendado para novas decisoes.

Quando uma ADR for substituida, a ADR antiga deve referenciar a nova em `Relacao com ADRs existentes`.

## Processo de ciclo de vida

1. Autor cria ADR como `Proposed` quando a decisao ainda estiver em debate.
2. Revisao tecnica ocorre via PR.
3. Ao aprovar, atualizar para `Accepted`.
4. Se houver nova decisao conflitante, criar nova ADR e marcar anterior como `Superseded`.
5. ADRs nao devem ser apagadas; o historico deve ser preservado.

## Regras de qualidade para ADR

- Explicar problema, decisao e impacto com clareza.
- Evitar texto generico sem criterio verificavel.
- Registrar alternativas reais e trade-offs.
- Manter coerencia com as ADRs anteriores, citando relacoes explicitas.

## Opcoes consideradas

1. Nao adotar modelo formal de ADR
2. Adotar modelo Nygard minimo (contexto, decisao, consequencias)
3. Adotar MADR atualizado com adaptacoes leves (escolhida)

## Analise das opcoes

### 1. Sem modelo formal

- Pro: menor esforco inicial.
- Contra: baixa consistencia e menor governanca documental.

### 2. Modelo Nygard minimo

- Pro: simplicidade.
- Contra: pode faltar estrutura para comparacao de opcoes e governanca de status em times em crescimento.

### 3. MADR atualizado com adaptacoes

- Pro: equilibrio entre padrao robusto e praticidade.
- Pro: melhora rastreabilidade e auditoria de decisoes.
- Contra: exige disciplina de preenchimento nas novas ADRs.

## Consequencias

### Positivas

- Padronizacao clara para futuras decisoes arquiteturais.
- Maior previsibilidade na revisao de ADRs.
- Historico mais facil de consultar e manter.

### Negativas

- Pequeno aumento de tempo para redacao de cada ADR.

### Neutras

- O modelo pode evoluir por nova ADR, mantendo compatibilidade historica.

## Plano de adocao

1. Aplicar este modelo em todas as novas ADRs.
2. Ajustar ADRs antigas somente quando forem atualizadas por necessidade real.
3. Incluir validacao do formato de ADR no checklist de PR arquitetural.

## Criterios de conformidade para PR

- Arquivo segue nomenclatura `NNNN-descricao-curta-kebab-case.md`.
- Secoes obrigatorias estao presentes.
- Status e metadados estao preenchidos.
- Alternativas e consequencias estao claramente descritas.
- Relacoes com ADRs anteriores foram registradas quando aplicavel.

## Relacao com ADRs existentes

- Padroniza o formato usado em `adrs/0001-arquitetura-hexagonal.md`.
- Padroniza o formato usado em `adrs/0002-adocao-principios-solid.md`.

## Referencias

- MADR: Markdown Architectural Decision Records
- Michael Nygard, Documenting Architecture Decisions
