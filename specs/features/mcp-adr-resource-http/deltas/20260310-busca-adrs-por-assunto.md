# Delta: busca-adrs-por-assunto

- Date: 2026-03-10
- Feature: `specs/features/mcp-adr-resource-http/spec.md`
- Status: Approved

## Contexto da mudanca

A feature atual cobre listagem de ADRs e consulta por identificador, mas ainda exige que o cliente conheca previamente o id da ADR para descoberta de conteudo. Esta mudanca adiciona uma tool MCP de busca por assunto para permitir descoberta semantica de ADRs, reduzindo custo de navegacao e melhorando uso remoto via HTTP por agentes e clientes MCP.

## Requisitos alterados

- Adicionado: O sistema SHALL expor uma tool MCP para pesquisar ADRs por assunto, recebendo um termo textual obrigatorio.
- Adicionado: O sistema SHALL pesquisar o termo informado no titulo e no conteudo das ADRs disponiveis em `adrs/`.
- Adicionado: O sistema SHALL retornar somente ADRs com correspondencia ao assunto pesquisado.
- Adicionado: O sistema SHALL retornar, para cada ADR encontrada, os metadados `id`, `titulo`, `status`, `data` e `caminho`.
- Adicionado: O sistema SHALL aceitar parametro opcional `limite` para quantidade maxima de resultados, com valor padrao quando ausente.
- Adicionado: O sistema SHALL ordenar resultados por relevancia de correspondencia e, em empate, por identificador crescente.
- Adicionado: O sistema SHALL retornar colecao vazia quando nao houver correspondencias para o assunto pesquisado.
- Adicionado: O sistema SHALL retornar erro semantico de validacao quando o assunto for vazio, nulo ou composto apenas por espacos.
- Alterado: O sistema SHALL expor recursos MCP de ADR contemplando listagem, consulta por id e busca por assunto.

## Cenarios impactados

### Cenario: Buscar ADRs por assunto com sucesso

- GIVEN que existem ADRs com o termo "hexagonal" no titulo ou conteudo
- WHEN um cliente MCP executar a tool de busca informando o assunto "hexagonal"
- THEN o servidor deve retornar as ADRs correspondentes
- AND cada item deve conter `id`, `titulo`, `status`, `data` e `caminho`
- AND os resultados devem respeitar ordenacao por relevancia e desempate por id crescente

### Cenario: Buscar ADRs por assunto sem resultados

- GIVEN que nao existem ADRs correspondentes ao assunto informado
- WHEN um cliente MCP executar a tool de busca
- THEN o servidor deve retornar colecao vazia

### Cenario: Buscar ADRs por assunto com limite

- GIVEN que existem mais resultados do que o valor de `limite`
- WHEN um cliente MCP executar a busca com `limite` igual a 2
- THEN o servidor deve retornar no maximo 2 ADRs
- AND deve manter a ordenacao definida para priorizacao de resultados

### Cenario: Buscar ADRs por assunto invalido

- GIVEN que o cliente MCP informa assunto vazio, nulo ou apenas espacos
- WHEN a tool de busca for executada
- THEN o servidor deve retornar erro funcional de validacao
- AND a mensagem deve informar que o assunto e obrigatorio

## Impacto esperado em codigo e testes

- Codigo:
  - Novo contrato de entrada em `domain.port.in` para busca por assunto.
  - Novo caso de uso em `application.usecase` para orquestrar validacao, busca e ordenacao.
  - Evolucao de `domain.port.out.AdrRepositoryPort` para suportar consulta por termo textual, ou criacao de porta dedicada de busca mantendo DIP.
  - Novo endpoint/tool em `adapter.in.mcp` para expor a operacao `buscar_adrs_por_assunto`.
  - Ajustes em `adapter.out.filesystem` para aplicar filtro textual em titulo e conteudo das ADRs.
- Testes:
  - Teste de caso de uso cobrindo sucesso, sem resultado, limite e validacao de entrada.
  - Teste do adaptador de entrada MCP para contrato da nova tool.
  - Teste do adaptador de saida filesystem para criterio de busca e ordenacao.

## Rastreabilidade

- ADRs relacionadas:
  - `adrs/0001-arquitetura-hexagonal.md`
  - `adrs/0002-adocao-principios-solid.md`
  - `adrs/0004-adocao-spec-driven-design.md`
  - `adrs/0005-modelo-e-diretorio-de-specs-por-feature.md`
- PR: <preencher>
- Issues/tickets: <preencher>
