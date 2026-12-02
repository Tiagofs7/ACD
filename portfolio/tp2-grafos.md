# TP2 - Grafos e caminhos mínimos

## Objetivo

Implementar algoritmos de grafos e comparar o desempenho de Dijkstra e Bellman-Ford usando lista e matriz de adjacência.

## O que foi feito

- Implementei as representações por lista e matriz de adjacência e um leitor para os grafos fornecidos no trabalho.
- Trabalhei com nove algoritmos: busca em largura, busca em profundidade, ordenação topológica, Kruskal, Prim, Bellman-Ford, Dijkstra, Floyd-Warshall e Ford-Fulkerson.
- Preparei testes de corretude e um menu que mostra um grafo pequeno, o resultado de cada algoritmo e seu tempo de execução.
- Comparei Dijkstra e Bellman-Ford nas duas representações usando 15 grafos, com dez medições por combinação. Foram 600 medições de tempo e de bytes alocados durante as chamadas dos algoritmos.
- Organizei os resultados em arquivos CSV, boxplots, artigo e apresentação.

## Dificuldades e decisões

Os arquivos de entrada numeram os vértices a partir de 1, enquanto o código usa índices a partir de 0. Também havia arcos repetidos; para que lista e matriz representassem o mesmo grafo, o leitor manteve o menor peso de cada par de vértices. Por isso, a densidade real foi calculada separadamente da densidade indicada no nome dos arquivos.

Antes de medir, comparei as distâncias obtidas nas duas representações. O carregamento dos grafos ficou fora do tempo registrado. A medida de bytes alocados durante a execução do algoritmo não foi tratada como memória total ocupada pelo grafo; essa ocupação foi medida em um experimento separado.

## O que aprendi

Entendi melhor como a escolha da representação afeta o custo de percorrer os vizinhos de cada vértice. Nas amostras analisadas, a lista foi mais rápida na maior parte das comparações, mas não em todas. Isso reforçou a importância de olhar cada combinação de algoritmo e grafo, em vez de tomar um único resultado como regra geral.

Também aprendi a separar corretude, tempo de execução e uso de memória: cada medida responde a uma pergunta diferente e precisa ser interpretada dentro do que foi efetivamente medido.
