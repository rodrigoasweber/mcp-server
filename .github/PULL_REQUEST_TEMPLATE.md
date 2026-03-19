## Resumo

Descreva de forma objetiva o que esta mudando e por que.

## Tipo de mudanca

- [ ] Feature
- [ ] Correcao de bug
- [ ] Refatoracao tecnica sem impacto funcional
- [ ] Atualizacao documental

## Referencias arquiteturais e funcionais

### ADRs consultadas

- [ ] `adrs/0001-arquitetura-hexagonal.md`
- [ ] `adrs/0002-adocao-principios-solid.md`
- [ ] `adrs/0003-modelo-de-adr-adotado.md`
- [ ] `adrs/0004-adocao-spec-driven-design.md`
- [ ] `adrs/0005-modelo-e-diretorio-de-specs-por-feature.md`
- [ ] Outra(s): <listar>

### Spec e deltas

- Feature key: `<feature-key>`
- Spec principal: `specs/features/<feature-key>/spec.md`
- Delta(s) aplicavel(is): `specs/features/<feature-key>/deltas/<arquivo>.md`

Marque uma opcao:

- [ ] Esta PR implementa/atualiza comportamento funcional e referencia spec/delta.
- [ ] Esta PR e puramente tecnica e nao altera comportamento funcional (justificar abaixo).

Justificativa (quando puramente tecnica):

<preencher>

## Impacto em testes

Liste os cenarios impactados e os testes criados/atualizados.

- Cenario 1: <descricao>
- Cenario 2: <descricao>
- Testes adicionados/atualizados: <arquivos>

## Checklist de conformidade

- [ ] A implementacao esta alinhada a Arquitetura Hexagonal (ADR 0001).
- [ ] O design respeita principios SOLID (ADR 0002).
- [ ] A intencao funcional esta refletida na spec/delta (ADR 0004).
- [ ] A organizacao de specs por feature foi respeitada (ADR 0005).
- [ ] Nao existe regra de negocio em adaptadores de entrada.
- [ ] Testes cobrem os cenarios principais definidos na spec/delta.

## Evidencias (opcional)

- Logs:
- Prints:
- Observacoes de rollout/risco:
