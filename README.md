# MCP Server

Um servidor MCP (Model Context Protocol) implementado em Java com Spring Boot, seguindo arquitetura hexagonal e princípios SOLID.

## 🎯 Objetivo

Fornecer uma implementação robusta de um servidor MCP que integra recursos de busca e consulta de ADRs (Architecture Decision Records) através de ferramentas especializadas.

## 🏗️ Arquitetura

- **Arquitetura Hexagonal**: Separação clara entre domínio, aplicação e adaptadores
- **SOLID Principles**: Aplicados no design das classes e interfaces
- **Spec-Driven Design**: Desenvolvimento guiado por especificações de features

## 📦 Tecnologias

- Java 21+
- Spring Boot 3.x
- Maven

## 🚀 Como Usar

### Pré-requisitos
- JDK 21+
- Maven 3.8+

### Build
```bash
./mvnw clean package
```

### Executar
```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=local
```

O servidor estará disponível em `http://localhost:8080`

## 📚 Documentação

- **ADRs**: Veja [adrs/](adrs/) para decisões arquiteturais adotadas
- **Specs**: Veja [specs/features/](specs/features/) para especificações de funcionalidades

## 🧪 Testes

```bash
./mvnw test
```

## 📝 Licença

Código aberto para uso educacional e comercial.
