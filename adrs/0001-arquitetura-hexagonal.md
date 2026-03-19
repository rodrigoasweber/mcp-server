# ADR 0001: Adotar Arquitetura Hexagonal no Projeto MCP

- Status: Accepted
- Date: 2026-03-09
- Deciders: Time de arquitetura e manutencao do projeto
- Consulted: Time de backend
- Informed: Stakeholders tecnicos do produto

## Contexto

O projeto atualmente esta em fase inicial e precisa de uma diretriz arquitetural clara para:

- reduzir acoplamento entre regra de negocio e frameworks;
- facilitar testes de unidade sem dependencia de infraestrutura;
- permitir evolucao de integracoes externas sem reescrever o dominio;
- manter coesao e legibilidade conforme o sistema crescer.

Como o projeto usa Java + Spring Boot, existe risco de concentrar logica de dominio em controllers, services e entidades de persistencia orientadas ao framework. Isso dificulta manutencao e aumenta custo de mudanca.

## Drivers de decisao

- Isolar o nucleo de negocio de detalhes tecnicos.
- Aumentar testabilidade por meio de portas e doubles.
- Preservar flexibilidade para trocar adaptadores (HTTP, banco, mensageria, MCP transport).
- Definir regras simples e auditaveis para organizacao de codigo.

## Decisao

Adotar Arquitetura Hexagonal (Ports and Adapters) como padrao oficial para o projeto.

### Regras arquiteturais

- O dominio nao depende de Spring, JPA, HTTP, SDKs externos ou classes de infraestrutura.
- Casos de uso (camada de aplicacao) orquestram o dominio e dependem apenas de portas.
- Adaptadores de entrada traduzem protocolos externos para comandos/queries da aplicacao.
- Adaptadores de saida implementam portas para persistencia, mensageria e integracoes.
- Dependencias sempre apontam para dentro: `adapter -> application -> domain`.

### Estrutura de pacotes recomendada

```text
com.weber.mcp
  domain/
    model/
    service/
    event/
    exception/
    port/
      in/
      out/
  application/
    usecase/
    dto/
    mapper/
  adapter/
    in/
      web/
      mcp/
      messaging/
    out/
      persistence/
      external/
      messaging/
  config/
```

### Convencoes de implementacao

- Portas de entrada (`domain.port.in`) definem contratos de casos de uso.
- Portas de saida (`domain.port.out`) definem contratos para recursos externos.
- Implementacoes concretas ficam em `adapter.out.*`.
- Controllers, handlers e endpoints ficam em `adapter.in.*`.
- Beans Spring de composicao ficam em `config/` e nao no dominio.

### Testes esperados por camada

- `domain`: testes puros, sem Spring.
- `application`: testes de caso de uso com mocks/fakes de portas de saida.
- `adapter.in`: testes de contrato e serializacao/protocolo.
- `adapter.out`: testes de integracao com recursos reais ou testcontainers.

## Opcoes consideradas

1. Manter arquitetura em camadas tradicional (Controller-Service-Repository)
2. Adotar Clean Architecture completa (com multiplos aneis e boundaries)
3. Adotar Arquitetura Hexagonal (escolhida)

## Analise das opcoes

### 1. Arquitetura em camadas tradicional

- Pro: simples de iniciar, amplamente conhecida.
- Contra: tende a acoplar regra de negocio a framework e persistencia.
- Contra: dificulta troca de integracoes e testes isolados.

### 2. Clean Architecture completa

- Pro: alto nivel de isolamento e consistencia conceitual.
- Contra: pode introduzir sobrecarga inicial para o tamanho atual do projeto.
- Contra: curva de aprendizado maior para o time no curto prazo.

### 3. Arquitetura Hexagonal

- Pro: bom equilibrio entre isolamento, simplicidade e evolucao incremental.
- Pro: facilita testes e substituicao de adaptadores.
- Contra: exige disciplina de pacotes e revisao de PRs para evitar regressao arquitetural.

## Consequencias

### Positivas

- Menor acoplamento com Spring e infraestrutura.
- Maior confiabilidade de testes unitarios e de contrato.
- Evolucao de protocolos de entrada e saida com menor impacto no dominio.

### Negativas

- Mais classes/interfaces no inicio.
- Necessidade de padronizar naming e ownership por modulo.

### Neutras

- Nem toda funcionalidade precisa nascer com todos os adaptadores; crescimento pode ser incremental, respeitando as portas.

## Plano de adocao

1. Criar pacotes base conforme estrutura definida nesta ADR.
2. Implementar o primeiro caso de uso completo (porta in + caso de uso + porta out + adaptadores).
3. Escrever testes de unidade para dominio/aplicacao e ao menos um teste de integracao de adaptador de saida.
4. Registrar checklist arquitetural no template de PR.

## Criterios de conformidade para PR

- Nao ha import de Spring/JPA no `domain`.
- Caso de uso depende de interfaces de porta, nao de implementacoes.
- Adaptador de entrada nao contem regra de negocio.
- Adaptador de saida nao vaza detalhes tecnicos para o dominio.
- Testes cobrem comportamento principal do caso de uso.

## Referencias

- Alistair Cockburn, Hexagonal Architecture (Ports and Adapters)
- Thoughtworks Technology Radar (separacao de dominio e infraestrutura)
- MADR (Markdown Architectural Decision Records) como formato de registro
