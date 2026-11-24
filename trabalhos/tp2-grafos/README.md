# TP2 - Grafos

Implementações e experimento do segundo trabalho prático de Algoritmos e Classificação de Dados.

As classes básicas seguem o modelo UML da disciplina: `IGraph`, `Vertex`, `Edge`,
`GraphType`, `AdjListGraph` e `AdjMatrixGraph`. Os vértices são numerados de zero
a `numVertices() - 1`. A aresta sem peso explícito recebe peso 1.

O pacote com os 15 grafos do experimento ainda precisa ser incluído.

## Algoritmos implementados

- Busca em largura
- Busca em profundidade
- Ordenação topológica (dígrafos sem ciclos)

## Testes

Na pasta do TP2:

```bash
javac -d out src/main/java/acd/tp2/grafos/*.java src/main/java/acd/tp2/algoritmos/*.java src/test/java/acd/tp2/grafos/*.java src/test/java/acd/tp2/algoritmos/*.java
java -cp out acd.tp2.grafos.TestesRepresentacoes
java -cp out acd.tp2.algoritmos.TestesBuscas
```
