// Exercício: Algoritmo de Ordenação Híbrido
// Alunos: Tiago Saraçol e João Munhoz

import java.util.Arrays;

public class OrdenacaoHibrida {
    // Em subvetores de ate 10 elementos, o InsertionSort evita novas chamadas
    // recursivas e faz poucos deslocamentos. Para trechos maiores, o QuickSort
    // divide o vetor. O limite 10 e uma escolha pratica para este exercicio.
    private static final int LIMITE = 10;

    public static void ordenar(int[] vetor) {
        if (vetor == null) {
            throw new IllegalArgumentException("O vetor nao pode ser nulo.");
        }
        quickSortHibrido(vetor, 0, vetor.length - 1);
    }

    private static void quickSortHibrido(int[] vetor, int inicio, int fim) {
        if (inicio >= fim) {
            return;
        }

        if (fim - inicio + 1 <= LIMITE) {
            insertionSort(vetor, inicio, fim);
            return;
        }

        int posicaoPivo = particionar(vetor, inicio, fim);
        quickSortHibrido(vetor, inicio, posicaoPivo - 1);
        quickSortHibrido(vetor, posicaoPivo + 1, fim);
    }

    // Particao de Lomuto: usa o ultimo elemento como pivo.
    private static int particionar(int[] vetor, int inicio, int fim) {
        int pivo = vetor[fim];
        int i = inicio - 1;

        for (int j = inicio; j < fim; j++) {
            if (vetor[j] <= pivo) {
                i++;
                trocar(vetor, i, j);
            }
        }

        trocar(vetor, i + 1, fim);
        return i + 1;
    }

    // Ordena apenas o subvetor inclusivo [inicio, fim].
    private static void insertionSort(int[] vetor, int inicio, int fim) {
        for (int i = inicio + 1; i <= fim; i++) {
            int chave = vetor[i];
            int j = i - 1;

            while (j >= inicio && vetor[j] > chave) {
                vetor[j + 1] = vetor[j];
                j--;
            }
            vetor[j + 1] = chave;
        }
    }

    private static void trocar(int[] vetor, int i, int j) {
        int temporario = vetor[i];
        vetor[i] = vetor[j];
        vetor[j] = temporario;
    }

    private static void testar(String nome, int[] entrada) {
        int[] esperado = entrada.clone();
        Arrays.sort(esperado);

        int[] resultado = entrada.clone();
        ordenar(resultado);

        if (!Arrays.equals(resultado, esperado)) {
            throw new AssertionError(nome + ": esperado " + Arrays.toString(esperado)
                    + ", obtido " + Arrays.toString(resultado));
        }
        System.out.println(nome + ": " + Arrays.toString(resultado) + " - OK");
    }

    public static void main(String[] args) {
        testar("Vetor vazio", new int[] {});
        testar("Um elemento", new int[] { 7 });
        testar("Desordenado", new int[] { 8, 3, 5, 1, 9, 2, 7, 4 });
        testar("Ja ordenado", new int[] { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12 });
        testar("Ordem inversa", new int[] { 12, 11, 10, 9, 8, 7, 6, 5, 4, 3, 2, 1 });
        testar("Repetidos", new int[] { 4, 2, 4, 1, 2, 4, 1, 2, 4, 1, 2, 4 });
        testar("Negativos e zero", new int[] { 0, -3, 8, -1, 5, -10, 2, -3, 0, 7, -8 });
        testar("Limite de 10", new int[] { 10, 9, 8, 7, 6, 5, 4, 3, 2, 1 });
        testar("Acima do limite", new int[] { 11, 10, 9, 8, 7, 6, 5, 4, 3, 2, 1 });
        System.out.println("Todos os testes passaram.");
    }
}
