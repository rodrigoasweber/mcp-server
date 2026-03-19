# ADR 0004: Adocao de Spec-Driven Design com OpenSpec no Projeto MCP

- Status: Accepted
- Date: 2026-03-09
- Deciders: Time de arquitetura e manutencao do projeto
- Consulted: Time de backend
- Informed: Stakeholders tecnicos do produto

## Contexto

Com a Arquitetura Hexagonal (ADR 0001) e os principios SOLID (ADR 0002), o projeto ja possui base arquitetural e diretrizes de design. Ainda assim, existe um gap na etapa anterior a implementacao: como explicitar requisitos, cenarios e impacto de mudanca antes do codigo.

Sem um processo de especificacao leve e versionado, surgem riscos de:

- implementacao orientada por interpretacao individual de prompts/issues;
- PRs com foco excessivo no diff de codigo, sem visibilidade clara da intencao;
- regressao funcional por requisitos implicitos nao registrados;
- dificuldade de revisao e onboarding em mudancas maiores.

O OpenSpec (https://openspec.dev/) propoe um framework leve de Spec-Driven Design, orientado a evolucao de requisitos por meio de especificacoes versionadas e deltas de mudanca.

## Drivers de decisao

- Tornar explicita a intencao da mudanca antes da implementacao.
- Melhorar qualidade de revisao tecnica com foco em comportamento esperado.
- Reduzir retrabalho por desalinhamento de requisitos.
- Preservar rastreabilidade entre requisito, implementacao e teste.
- Manter processo leve, incremental e compativel com fluxo de PR atual.

## Decisao

Adotar Spec-Driven Design com OpenSpec como pratica oficial de planejamento e evolucao funcional no projeto.

## Escopo da adocao

- Toda mudanca funcional nova ou relevante deve iniciar por uma spec ou delta de spec.
- Ajustes estritamente tecnicos (ex.: refatoracao interna sem impacto comportamental) podem ser isentos, desde que explicitados no PR.
- Specs devem ser versionadas no repositorio e revisadas junto ao codigo.

## Modelo minimo de spec

Cada spec (ou delta) deve conter, no minimo:

- objetivo da mudanca;
- requisitos em linguagem verificavel (ex.: "O sistema SHALL ...");
- cenarios principais (GIVEN/WHEN/THEN);
- restricoes e criterios de aceite;
- impacto esperado em componentes/camadas.

## Fluxo de trabalho definido

1. Criar ou atualizar spec antes de codificar.
2. Revisar spec/delta com foco em clareza de requisito e impacto.
3. Implementar codigo aderente a spec aprovada.
4. Atualizar/criar testes para cobrir cenarios da spec.
5. Submeter PR com link explicito entre spec, codigo e testes.

## Regras de integracao com arquitetura existente

- Spec descreve comportamento de negocio e contratos, nao detalhes acoplados a framework.
- Casos de uso e portas devem refletir os requisitos definidos na spec.
- Adaptadores de entrada/saida devem implementar os cenarios sem vazar regra de negocio.
- Testes de dominio/aplicacao devem mapear os cenarios centrais descritos.

## Opcoes consideradas

1. Manter planejamento informal por issue/prompt e diff de codigo
2. Adotar template proprio de especificacao sem ferramenta dedicada
3. Adotar Spec-Driven Design com OpenSpec (escolhida)

## Analise das opcoes

### 1. Planejamento informal

- Pro: menor friccao inicial.
- Contra: baixa rastreabilidade de intencao e criterio de aceite.
- Contra: maior chance de interpretacao ambigua em mudancas complexas.

### 2. Template proprio sem ferramenta dedicada

- Pro: flexibilidade total de formato.
- Contra: maior risco de inconsistencias entre equipes e PRs.
- Contra: menor padronizacao para revisao por deltas de requisito.

### 3. OpenSpec

- Pro: framework leve, open source e orientado a deltas de requisito.
- Pro: melhora revisao por intencao, nao apenas por diff de codigo.
- Pro: compativel com diferentes agentes/ferramentas de desenvolvimento.
- Contra: exige disciplina inicial do time para escrever specs objetivas.

## Consequencias

### Positivas

- Melhor alinhamento entre negocio, arquitetura e implementacao.
- PRs mais auditaveis, com intencao e cenarios explicitados.
- Maior previsibilidade de testes e menor risco de regressao funcional.

### Negativas

- Etapa adicional de escrita/revisao antes de codificar.
- Curva de aprendizado inicial para padrao de specs.

### Neutras

- A adocao pode ser incremental, priorizando features novas e mudancas de maior risco.

## Plano de adocao

1. Definir estrutura inicial de diretorio de specs no repositorio.
2. Publicar template minimo de spec e checklist de PR.
3. Aplicar o fluxo em novas features a partir desta ADR.
4. Revisar eficacia apos 30 dias e ajustar convencoes por nova ADR se necessario.

## Criterios de conformidade para PR

- PR funcional inclui referencia para spec ou delta correspondente.
- Requisitos e cenarios da spec estao refletidos no comportamento implementado.
- Testes cobrem ao menos os cenarios principais descritos.
- Excecoes (mudanca tecnica sem impacto funcional) estao justificadas no PR.

## Relacao com ADRs existentes

- Complementa `adrs/0001-arquitetura-hexagonal.md` ao definir a etapa de especificacao antes da implementacao em portas/adaptadores.
- Complementa `adrs/0002-adocao-principios-solid.md` ao orientar como requisitos guiam design coeso e testavel.
- Segue o modelo definido em `adrs/0003-modelo-de-adr-adotado.md`.

## Referencias

- OpenSpec: https://openspec.dev/
- Repositorio OpenSpec: https://github.com/Fission-AI/OpenSpec/
- MADR (Markdown Architectural Decision Records)
