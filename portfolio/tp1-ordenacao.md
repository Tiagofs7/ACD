# TP1 - Algoritmos de ordenação

## Objetivo

Implementar dez algoritmos de ordenação e comparar o comportamento deles por meio de testes e experimentos de desempenho.

## O que foi feito

- Implementei Bubble, Insertion, Selection, Shell, Heap, Merge, Quick, Counting, Radix e Bucket Sort.
- Preparei testes com entradas crescentes, decrescentes, aleatórias e repetidas.
- Criei executores com aquecimentos da JVM, cópias equivalentes das entradas e medição somente da ordenação.
- Registrei 4.620 tempos individuais, com 35 repetições por configuração.
- Calculei média, mediana, mínimo, máximo e desvio-padrão.
- Organizei os resultados em gráficos, relatório técnico e apresentação.

## Dificuldades e decisões

O maior desafio foi executar algoritmos quadráticos com 100.000 elementos. Bubble, Insertion e Selection exigiram bastante tempo, então os limites foram definidos por grupo de algoritmo. Quick Sort também precisou de uma escolha de pivô mais adequada e controle da recursão para trabalhar com entradas ordenadas de até 1.000.000 de elementos.

Os algoritmos lineares foram analisados separadamente porque dependem do domínio dos valores. Counting e Radix receberam inteiros não negativos, enquanto Bucket recebeu valores normalizados no intervalo de zero inclusive a um exclusivo.

## O que aprendi

Entendi melhor a diferença entre complexidade assintótica e tempo observado. Algoritmos com a mesma ordem de crescimento podem ter resultados diferentes por causa de acesso à memória, quantidade de movimentações e detalhes da implementação.

Também ficou claro que a configuração inicial da entrada pode mudar muito o resultado. Bubble e Insertion foram rápidos em vetores crescentes, mas ficaram muito mais lentos nas entradas decrescentes e aleatórias. Counting Sort obteve os menores tempos quando o domínio dos inteiros permaneceu limitado, mas essa vantagem depende das condições da entrada.
