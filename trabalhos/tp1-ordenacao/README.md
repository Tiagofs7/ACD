# TP1 - Algoritmos de ordenação

Trabalho pratico da disciplina de Algoritmos e Classificação de Dados.

O objetivo e implementar e comparar algoritmos de ordenacao em Java, realizando testes de corretude e experimentos de desempenho.

## Algoritmos

- [x] Bubble Sort
- [x] Insertion Sort
- [x] Selection Sort
- [x] Shell Sort
- [x] Heap Sort
- [x] Merge Sort
- [x] Quick Sort
- [x] Counting Sort
- [x] Radix Sort
- [x] Bucket Sort

## Estrutura

- `docs/`: enunciado e documentação do trabalho;
- `src/main/java/`: implementacoes dos algoritmos;
- `src/test/java/`: testes de corretude;
- `dados/`: tempos brutos e dados processados;
- `graficos/`: graficos produzidos a partir dos experimentos;
- `relatorio/`: texto do relatório ou artigo;
- `apresentacao/`: material da apresentação.

## Executando os testes

Na pasta `trabalhos/tp1-ordenacao`, execute:

```bash
javac -d out $(find src/main/java src/test/java -name "*.java")
java -cp out acd.tp1.ordenacao.TestesOrdenacao
java -cp out acd.tp1.ordenacao.TestesOrdenadoresLineares
```

O comando de teste compara cada implementacao com `Arrays.sort`. Esse método e usado apenas como referencia de corretude, nunca como implementacao dos algoritmos solicitados.

## Coleta inicial de tempos

O executor abaixo mede os sete algoritmos baseados em comparação. Ele faz aquecimentos antes da coleta, usa a mesma entrada para todos os algoritmos de uma configuracao e mede somente o trecho de ordenação.

```bash
java -cp out acd.tp1.experimentos.ExecutorExperimentosComparacao --rapido
java -cp out acd.tp1.experimentos.ExecutorExperimentosLineares --rapido
```

O modo `--rapido` serve apenas para validar o fluxo e utiliza três repetições, portanto seus dados não fazem parte dos resultados finais. Sem esse argumento, são executadas dez repetições por configuração. O executor de comparação utiliza vetores de 1.000, 5.000 e 10.000 elementos, enquanto o executor dos algoritmos lineares utiliza vetores de 1.000, 10.000, 100.000 e 1.000.000 de elementos.

Os dados são gravados em:

- `dados/brutos/tempos-comparacao.csv`;
- `dados/brutos/tempos-lineares.csv`.

## Restrições dos algoritmos lineares

- `countingSort` e `radixSort` recebem vetores de inteiros nao negativos;
- `bucketSort` recebe valores `double` no intervalo `[0, 1)`;
- essas condicoes devem ser registradas na metodologia e consideradas na análise dos resultados.

## Proximas etapas

- [x] Estrutura inicial do projeto
- [x] Testes de corretude para os algoritmos implementados
- [x] Implementar os sete algoritmos de comparação
- [x] Implementar Counting, Radix e Bucket Sort
- [x] Criar os executores de experimentos
- [ ] Coletar os tempos definitivos e gerar gráficos
- [ ] Elaborar relatorio e apresentação
