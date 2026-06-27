public class App {

    static class No {
        int dado;
        No proximo;

        No(int dado) {
            this.dado = dado;
        }
    }

    static class ListaEncadeada {
        No inicio;

        void inserirNoFinal(int valor) {
            No novo = new No(valor);
            if (inicio == null) {
                inicio = novo;
                return;
            }

            No atual = inicio;
            while (atual.proximo != null) {
                atual = atual.proximo;
            }
            atual.proximo = novo;
        }

        // 1) Pesquisa um valor na lista
        int pesquisa(int valor) {
            No atual = inicio;
            while (atual != null) {
                if (atual.dado == valor) {
                    return 1;
                }
                atual = atual.proximo;
            }
            return 0;
        }

        // 2) Verifica se a lista está em ordem crescente
        boolean estaEmOrdemCrescente() {
            if (inicio == null || inicio.proximo == null) {
                return true;
            }

            No atual = inicio;
            while (atual.proximo != null) {
                if (atual.dado > atual.proximo.dado) {
                    return false;
                }
                atual = atual.proximo;
            }
            return true;
        }

        // 3) Remove todos os valores pares da lista
        void removerPares() {
            while (inicio != null && inicio.dado % 2 == 0) {
                inicio = inicio.proximo;
            }

            No atual = inicio;
            while (atual != null && atual.proximo != null) {
                if (atual.proximo.dado % 2 == 0) {
                    atual.proximo = atual.proximo.proximo;
                } else {
                    atual = atual.proximo;
                }
            }
        }

        void imprimir() {
            No atual = inicio;
            while (atual != null) {
                System.out.print(atual.dado + " ");
                atual = atual.proximo;
            }
            System.out.println();
        }
    }

    // 4) Soma dos elementos de um vetor usando recursividade
    static int somarVetorRecursivo(int[] vetor, int n) {
        if (vetor == null || n <= 0) {
            return 0;
        }
        if (n == 1) {
            return vetor[0];
        }
        return vetor[n - 1] + somarVetorRecursivo(vetor, n - 1);
    }

    // 5) Converte decimal para binário usando recursividade
    static String decimalParaBinario(int valor) {
        if (valor == 0) {
            return "0";
        }
        if (valor == 1) {
            return "1";
        }
        return decimalParaBinario(valor / 2) + (valor % 2);
    }

    public static void main(String[] args) {
        System.out.println("===== Exercício 1 e 2 =====");
        ListaEncadeada lista = new ListaEncadeada();
        lista.inserirNoFinal(10);
        lista.inserirNoFinal(20);
        lista.inserirNoFinal(30);
        lista.inserirNoFinal(40);

        System.out.println("Pesquisa 20 => " + lista.pesquisa(20));
        System.out.println("Pesquisa 25 => " + lista.pesquisa(25));
        System.out.println("Lista em ordem crescente? " + lista.estaEmOrdemCrescente());

        System.out.println("\n===== Exercício 3 =====");
        ListaEncadeada listaPares = new ListaEncadeada();
        listaPares.inserirNoFinal(2);
        listaPares.inserirNoFinal(7);
        listaPares.inserirNoFinal(4);
        listaPares.inserirNoFinal(9);
        listaPares.inserirNoFinal(6);
        listaPares.inserirNoFinal(11);
        listaPares.removerPares();

        System.out.print("Lista sem pares: ");
        listaPares.imprimir();

        System.out.println("\n===== Exercícios 4 e 5 =====");
        int[] vetor = {1, 2, 3, 4, 5};
        System.out.println("Soma do vetor recursiva: " + somarVetorRecursivo(vetor, vetor.length));
        System.out.println("Decimal para binario (13): " + decimalParaBinario(13));
    }
}
