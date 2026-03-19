# Feature: MCP Tool Busca de ADRs por Assunto

## Objetivo

Disponibilizar uma tool MCP que permita pesquisar ADRs por um assunto informado pelo cliente, retornando as ADRs mais relevantes para apoiar descoberta rapida de decisoes arquiteturais no repositorio.

## Requisitos

- O sistema SHALL expor uma tool MCP para pesquisar ADRs por assunto, recebendo ao menos um termo de busca textual.
- O sistema SHALL pesquisar o assunto nos metadados da ADR (id e titulo) e no conteudo textual da ADR.
- O sistema SHALL retornar apenas ADRs que possuam correspondencia com o assunto informado.
- O sistema SHALL retornar, para cada ADR encontrada, os metadados minimos `id`, `titulo`, `status`, `data` e `caminho`.
- O sistema SHALL permitir limitar a quantidade de resultados retornados por meio de parametro opcional, aplicando valor padrao quando nao informado.
- O sistema SHALL ordenar os resultados por relevancia de correspondencia e, em caso de empate, por identificador crescente.
- O sistema SHALL retornar colecao vazia quando nao houver correspondencias para o assunto pesquisado.
- O sistema SHALL validar entrada e retornar erro semantico quando o assunto informado for vazio ou invalido.
- O sistema SHALL manter a regra de busca no dominio/aplicacao, tratando leitura de arquivos ADR como detalhe de infraestrutura.

## Cenarios

### Cenario: Buscar ADRs por assunto com correspondencias

- GIVEN que existem ADRs contendo o termo "hexagonal" no titulo ou conteudo
- WHEN um cliente MCP executar a tool de busca informando o assunto "hexagonal"
- THEN o servidor deve retornar a lista de ADRs correspondentes
- AND cada item deve conter `id`, `titulo`, `status`, `data` e `caminho`
- AND os resultados devem estar ordenados por relevancia e desempate por id crescente

### Cenario: Buscar ADRs por assunto sem correspondencias

- GIVEN que nao existem ADRs contendo o assunto informado
- WHEN um cliente MCP executar a tool de busca
- THEN o servidor deve retornar uma colecao vazia

### Cenario: Buscar ADRs com limite de resultados

- GIVEN que existem mais ADRs correspondentes do que o limite solicitado
- WHEN um cliente MCP executar a tool de busca com parametro `limite` igual a 2
- THEN o servidor deve retornar no maximo 2 ADRs
- AND deve respeitar a ordenacao de relevancia definida

### Cenario: Buscar ADRs com assunto invalido

- GIVEN que o cliente MCP informa assunto vazio ou apenas espacos
- WHEN a tool de busca for executada
- THEN o servidor deve retornar erro funcional de validacao
- AND a mensagem deve indicar que o assunto e obrigatorio

## Criterios de aceite

- [ ] Existe tool MCP de busca de ADRs por assunto exposta para clientes.
- [ ] A busca considera titulo e conteudo das ADRs.
- [ ] O retorno contem metadados obrigatorios das ADRs encontradas.
- [ ] A ordenacao por relevancia e desempate por id esta implementada.
- [ ] O parametro de limite de resultados funciona com valor padrao e valor informado.
- [ ] Busca sem resultado retorna colecao vazia.
- [ ] Entrada invalida retorna erro funcional consistente.
- [ ] Implementacao segue arquitetura hexagonal e principios SOLID.
- [ ] Ha testes cobrindo cenario principal, alternativos e erro de validacao.

## Impacto arquitetural

- Portas de entrada (`domain.port.in`): `BuscarAdrsPorAssuntoUseCase` (novo)
- Casos de uso (`application.usecase`): `BuscarAdrsPorAssuntoService` (novo)
- Portas de saida (`domain.port.out`): evolucao de `AdrRepositoryPort` para suporte a busca por assunto, ou nova porta dedicada de consulta textual
- Adaptadores (`adapter.in`/`adapter.out`):
  - `adapter.in.mcp`: nova tool MCP para busca por assunto
  - `adapter.out.filesystem`: suporte a filtro textual sobre ADRs carregadas do filesystem
- Dados/persistencia: leitura de arquivos Markdown em `adrs/`, sem banco de dados

## Rastreabilidade

- ADRs relacionadas:
  - `adrs/0001-arquitetura-hexagonal.md`
  - `adrs/0002-adocao-principios-solid.md`
  - `adrs/0004-adocao-spec-driven-design.md`
  - `adrs/0005-modelo-e-diretorio-de-specs-por-feature.md`
- PR de implementacao: <preencher>
- Testes relacionados: <preencher caminhos de testes>
