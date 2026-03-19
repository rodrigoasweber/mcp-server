# Specs por Feature

Este diretorio segue a padronizacao definida na ADR `adrs/0005-modelo-e-diretorio-de-specs-por-feature.md`.

## Estrutura

```text
specs/features/
  _template/
    spec.md
    deltas/
      YYYYMMDD-descricao-curta.md
  <feature-key>/
    spec.md
    deltas/
      YYYYMMDD-descricao-curta.md
```

## Como usar

1. Crie a pasta da nova feature em kebab-case.
2. Copie `specs/features/_template/spec.md` para a pasta da feature como `spec.md`.
3. Para evolucoes funcionais, crie um delta em `deltas/` seguindo o padrao de nome.
4. Referencie os arquivos de spec/delta no PR.
