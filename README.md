# Padrões de Projeto - Template Method

---

## Estrutura do Projeto

- **Superclasse Abstrata (O Template):** `RelatorioDados` → Define o esqueleto do algoritmo no método `gerarSumario()`. Ela centraliza o estado comum (ID, analista, registros) e implementa comportamentos compartilhados, como o cálculo matemático de qualidade, garantindo que a estrutura do relatório seja padronizada.
- **Método Abstrato (Operação Primitiva):** `verificarAprovacao()` → É a "lacuna" deixada na superclasse que obriga cada tipo de relatório a definir seu próprio critério de aprovação (ex: 90% para manutenção vs 98% para circulação).
- **Método Gancho (Hook):** `getTipo()` → Um método com implementação padrão na superclasse que as subclasses podem optar por sobrescrever ou não, permitindo customizar partes opcionais do algoritmo.
- **Subclasses Concretas:** `RelatorioManutencao` e `RelatorioCirculacao` → Implementam as especificidades do negócio. Elas não alteram a ordem de execução do relatório, apenas fornecem as peças de lógica que faltavam para o template funcionar.
- **Testes:** `RelatorioManutencaoTest` e `RelatorioCirculacaoTest` → Validam com JUnit se o algoritmo final (sumário) está sendo montado corretamente, respeitando os limites de aprovação de cada categoria e garantindo a integridade dos dados via Getters e Setters.

---

## Diagrama de Classes

Abaixo está o diagrama de classes representando a estrutura da implementação. O destaque arquitetural deste padrão é a forte relação de herança (setas sólidas), ilustrando como a superclasse governa o fluxo de execução enquanto as subclasses especializam o comportamento, evitando a duplicação de código e padronizando processos.

<img width="595" height="627" alt="Diagrama - Templatemethod" src="https://github.com/user-attachments/assets/c836c7e8-4359-4ce3-b7c7-25e900172b8e" />
