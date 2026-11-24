# TP2 - Grafos

Implementações e experimento do segundo trabalho prático de Algoritmos e Classificação de Dados.

As classes básicas seguem o modelo UML da disciplina: `IGraph`, `Vertex`, `Edge`,
`GraphType`, `AdjListGraph` e `AdjMatrixGraph`. Os vértices são numerados de zero
a `numVertices() - 1`. A aresta sem peso explícito recebe peso 1.

Os 15 grafos fornecidos estão em `dados/entradas/RandomGraphSamples.zip`.
O formato `.gr` usa identificadores de vértice a partir de 1; o leitor converte
para a numeração interna a partir de 0. Como os arquivos contêm arcos dirigidos
repetidos, o leitor mantém apenas o menor peso de cada par origem-destino.
Isso permite comparar lista e matriz com exatamente o mesmo grafo. O arquivo
`dados/entradas/metadados.csv` registra a densidade nominal e a densidade real
(arestas distintas / (V × (V - 1))), que deve ser usada na interpretação dos resultados.

## Algoritmos implementados

- Busca em largura
- Busca em profundidade
- Ordenação topológica (dígrafos sem ciclos)
- Dijkstra (caminho mínimo, pesos não negativos)
- Bellman-Ford (caminho mínimo, aceita pesos negativos e detecta ciclos negativos alcançáveis)

## Testes

Na pasta do TP2:

```bash
javac -d out src/main/java/acd/tp2/grafos/*.java src/main/java/acd/tp2/algoritmos/*.java src/test/java/acd/tp2/grafos/*.java src/test/java/acd/tp2/algoritmos/*.java
java -cp out acd.tp2.grafos.TestesRepresentacoes
java -cp out acd.tp2.algoritmos.TestesBuscas
java -cp out acd.tp2.grafos.TestesLeitorGrafos
java -cp out acd.tp2.algoritmos.TestesCaminhosMinimos
```
