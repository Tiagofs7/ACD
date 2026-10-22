package br.edu.unipampa.acd.tp1.ordenacao;

import java.util.Arrays;

/**
 * Testes de corretude para Counting, Radix e Bucket Sort.
 */
public final class TestesOrdenadoresLineares {
    private TestesOrdenadoresLineares() {
    }

    public static void main(String[] args) {
        testarInteiros("Counting Sort", OrdenadoresLineares::countingSort);
        testarInteiros("Radix Sort", OrdenadoresLineares::radixSort);
        testarBucketSort();

        System.out.println("Todos os testes dos algoritmos lineares passaram.");
    }

    private static void testarInteiros(String nome, AlgoritmoInteiro algoritmo) {
        int[][] casos = {
            {1, 2, 3, 4, 5, 6},
            {9, 7, 5, 3, 1},
            {8, 2, 6, 1, 9, 3, 7, 4, 5},
            {4, 1, 4, 2, 4, 2, 1, 4},
            {802, 24, 2, 66, 170, 45, 75, 90},
            {42},
            {}
        };

        for (int[] caso : casos) {
            int[] entrada = Arrays.copyOf(caso, caso.length);
            int[] esperado = Arrays.copyOf(caso, caso.length);
            Arrays.sort(esperado);

            algoritmo.ordenar(entrada);

            if (!Arrays.equals(entrada, esperado)) {
                throw new AssertionError(nome + " falhou para a entrada " + Arrays.toString(caso));
            }
        }

        System.out.println(nome + ": OK");
    }

    private static void testarBucketSort() {
        double[] entrada = {0.78, 0.17, 0.39, 0.26, 0.72, 0.94, 0.21, 0.12, 0.23, 0.68};
        double[] esperado = Arrays.copyOf(entrada, entrada.length);
        Arrays.sort(esperado);

        OrdenadoresLineares.bucketSort(entrada);

        if (!Arrays.equals(entrada, esperado)) {
            throw new AssertionError("Bucket Sort falhou.");
        }

        System.out.println("Bucket Sort: OK");
    }

    @FunctionalInterface
    private interface AlgoritmoInteiro {
        void ordenar(int[] vetor);
    }
}
