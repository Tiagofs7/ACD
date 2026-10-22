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
java -cp out br.edu.unipampa.acd.tp1.ordenacao.TestesOrdenacao
```

O comando de teste compara cada implementacao com `Arrays.sort`. Esse método e usado apenas como referencia de corretude, nunca como implementacao dos algoritmos solicitados.

## Coleta inicial de tempos

O executor abaixo mede os sete algoritmos baseados em comparação. Ele faz aquecimentos antes da coleta, usa a mesma entrada para todos os algoritmos de uma configuracao e mede somente o trecho de ordenação.

```bash
java -cp out br.edu.unipampa.acd.tp1.experimentos.ExecutorExperimentosComparacao --rapido
```

O modo `--rapido` serve apenas para validar o fluxo. Sem esse argumento, sao executadas dez repetições para vetores de 1.000, 5.000 e 10.000 elementos, gerando `dados/brutos/tempos-comparacao.csv`. Antes da coleta final, os tamanhos devem ser discutidos e ajustados conforme o tempo de execução da maquina.

## Restrições dos algoritmos lineares

- `countingSort` e `radixSort` recebem vetores de inteiros nao negativos;
- `bucketSort` recebe valores `double` no intervalo `[0, 1)`;
- essas condicoes devem ser registradas na metodologia e consideradas na análise dos resultados.

## Proximas etapas

- [x] Estrutura inicial do projeto
- [x] Testes de corretude para os algoritmos implementados
- [ ] Implementar os demais algoritmos de comparação
- [ ] Implementar Counting, Radix e Bucket Sort
- [ ] Criar executor de experimentos
- [ ] Coletar tempos e gerar gráficos
- [ ] Elaborar relatorio e apresentação
