# Feature: MCP ADR Resource over HTTP

## Objetivo

Disponibilizar um servidor MCP em Java que exponha recursos de ADR do proprio repositorio para consumo por outros projetos, por meio de transporte HTTP, permitindo descoberta, consulta por identificador e busca por assunto de decisoes arquiteturais vigentes.

## Requisitos

- O sistema SHALL executar como servidor MCP com suporte de transporte HTTP.
- O sistema SHALL expor resources MCP no path base `/mcp/resources`.
- O sistema SHALL expor um resource MCP para listar ADRs disponiveis no diretorio `adrs/` em `GET /mcp/resources/adrs`.
- O sistema SHALL expor um resource MCP para consultar o conteudo completo de uma ADR por identificador (ex.: `0001`) em `GET /mcp/resources/adrs/{id}`.
- O sistema SHALL expor tools MCP no path base `/mcp/tools`.
- O sistema SHALL expor uma tool MCP para pesquisar ADRs por assunto em `GET /mcp/tools/adrs/search`, recebendo um termo textual obrigatorio.
- O sistema SHALL pesquisar o termo informado no titulo e no conteudo das ADRs disponiveis em `adrs/`.
- O sistema SHALL retornar somente ADRs com correspondencia ao assunto pesquisado.
- O sistema SHALL aceitar parametro opcional `limite` para quantidade maxima de resultados, com valor padrao quando ausente.
- O sistema SHALL ordenar resultados de busca por relevancia de correspondencia e, em empate, por identificador crescente.
- O sistema SHALL retornar colecao vazia quando nao houver correspondencias para o assunto pesquisado.
- O sistema SHALL retornar erro semantico de validacao quando o assunto for vazio, nulo ou composto apenas por espacos.
- O sistema SHALL retornar metadados minimos de cada ADR: `id`, `titulo`, `status`, `data` e `caminho`.
- O sistema SHALL retornar erro semantico quando a ADR solicitada nao existir.
- O sistema SHALL ordenar a listagem de ADR por identificador crescente.
- O sistema SHALL tratar leitura de arquivos ADR como detalhe de infraestrutura, preservando o dominio independente de framework.
- O sistema SHALL utilizar Spring AI como base de integracao MCP no adaptador de entrada.

## Cenarios

### Cenario: Listar ADRs disponiveis

- GIVEN que existem arquivos ADR validos no diretorio `adrs/`
- WHEN um cliente MCP invocar o resource `GET /mcp/resources/adrs`
- THEN o servidor deve retornar a colecao de ADRs ordenada por identificador crescente
- AND cada item deve conter `id`, `titulo`, `status`, `data` e `caminho`

### Cenario: Consultar ADR existente por identificador

- GIVEN que existe a ADR `0004` em `adrs/0004-adocao-spec-driven-design.md`
- WHEN um cliente MCP invocar o resource `GET /mcp/resources/adrs/0004`
- THEN o servidor deve retornar o conteudo completo da ADR
- AND o retorno deve incluir os metadados da ADR consultada

### Cenario: Consultar ADR inexistente

- GIVEN que nao existe ADR para o identificador solicitado
- WHEN um cliente MCP invocar o resource `GET /mcp/resources/adrs/{id}` com id inexistente
- THEN o servidor deve retornar erro de recurso nao encontrado
- AND a mensagem de erro deve indicar o identificador solicitado

### Cenario: Consumo remoto via HTTP

- GIVEN que o servidor MCP esta inicializado
- WHEN um cliente remoto se conectar via HTTP ao endpoint MCP
- THEN o cliente deve conseguir executar resources em `/mcp/resources`
- AND o cliente deve conseguir executar tools em `/mcp/tools`

### Cenario: Buscar ADRs por assunto com sucesso

- GIVEN que existem ADRs com o termo "hexagonal" no titulo ou conteudo
- WHEN um cliente MCP invocar a tool `GET /mcp/tools/adrs/search?assunto=hexagonal`
- THEN o servidor deve retornar as ADRs correspondentes
- AND cada item deve conter `id`, `titulo`, `status`, `data` e `caminho`
- AND os resultados devem respeitar ordenacao por relevancia e desempate por id crescente

### Cenario: Buscar ADRs por assunto sem resultados

- GIVEN que nao existem ADRs correspondentes ao assunto informado
- WHEN um cliente MCP invocar a tool `GET /mcp/tools/adrs/search`
- THEN o servidor deve retornar colecao vazia

### Cenario: Buscar ADRs por assunto com limite

- GIVEN que existem mais resultados do que o valor de `limite`
- WHEN um cliente MCP invocar a tool `GET /mcp/tools/adrs/search?assunto=<termo>&limite=2`
- THEN o servidor deve retornar no maximo 2 ADRs
- AND deve manter a ordenacao definida para priorizacao de resultados

### Cenario: Buscar ADRs por assunto invalido

- GIVEN que o cliente MCP informa assunto vazio, nulo ou apenas espacos
- WHEN a tool `GET /mcp/tools/adrs/search` for invocada com `assunto` invalido
- THEN o servidor deve retornar erro funcional de validacao
- AND a mensagem deve informar que o assunto e obrigatorio

## Criterios de aceite

- [ ] O servidor MCP responde via HTTP para clients externos.
- [ ] Resources MCP sao expostos em `/mcp/resources` e tools MCP sao expostas em `/mcp/tools`.
- [ ] Existe resource de listagem em `GET /mcp/resources/adrs` e resource de consulta por identificador em `GET /mcp/resources/adrs/{id}`.
- [ ] Existe tool de busca por assunto em `GET /mcp/tools/adrs/search` com termo obrigatorio e parametro opcional de limite.
- [ ] A listagem retorna metadados minimos obrigatorios e ordenacao por id.
- [ ] A busca por assunto considera titulo e conteudo das ADRs.
- [ ] A busca sem correspondencia retorna colecao vazia.
- [ ] A busca com assunto invalido retorna erro funcional consistente.
- [ ] Consulta por id inexistente retorna erro funcional consistente.
- [ ] Implementacao segue arquitetura hexagonal (dominio sem dependencia de Spring).
- [ ] Ha testes cobrindo listagem, consulta por id, busca por assunto, alternativos e erros.

## Impacto arquitetural

- Portas de entrada (`domain.port.in`): `ListarAdrsUseCase`, `ConsultarAdrPorIdUseCase`, `BuscarAdrsPorAssuntoUseCase`
- Casos de uso (`application.usecase`): `ListarAdrsService`, `ConsultarAdrPorIdService`, `BuscarAdrsPorAssuntoService`
- Portas de saida (`domain.port.out`): `AdrRepositoryPort` (leitura, parse e busca textual de ADR)
- Adaptadores (`adapter.in`/`adapter.out`):
  - `adapter.in.mcp` para resources MCP com Spring AI, incluindo tool de busca por assunto
  - `adapter.out.filesystem` para leitura de arquivos em `adrs/` e filtro textual por assunto
- Dados/persistencia: leitura de arquivos Markdown locais; sem banco de dados nesta fase

## Rastreabilidade

- ADRs relacionadas:
  - `adrs/0001-arquitetura-hexagonal.md`
  - `adrs/0002-adocao-principios-solid.md`
  - `adrs/0004-adocao-spec-driven-design.md`
  - `adrs/0005-modelo-e-diretorio-de-specs-por-feature.md`
- PR de implementacao: <preencher>
- Testes relacionados: <preencher caminhos de testes>
