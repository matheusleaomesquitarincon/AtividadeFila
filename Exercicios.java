package fila;

import java.util.*;

public class Exercicios {

    
    public static void rotacionar(Fila<Integer> fila, int k) {
        if (fila.vazia()) return;
        k = k % fila.tamanho();
        for (int i = 0; i < k; i++) {
            fila.enfileirar(fila.desenfileirar());
        }
    }

    
    public static void inverterPrimeirosK(Fila<Integer> fila, int k) {
        if (k <= 0 || fila.vazia()) return;
        Stack<Integer> pilha = new Stack<>();
        int n = fila.tamanho();
        k = Math.min(k, n);

        for (int i = 0; i < k; i++) {
            pilha.push(fila.desenfileirar());
        }
        while (!pilha.isEmpty()) {
            fila.enfileirar(pilha.pop());
        }
        for (int i = 0; i < n - k; i++) {
            fila.enfileirar(fila.desenfileirar());
        }
    }

    
    public static Fila<Integer> intercalar(Fila<Integer> A, Fila<Integer> B) {
        FilaEncadeada<Integer> C = new FilaEncadeada<>();
        int sizeA = A.tamanho(), sizeB = B.tamanho();
        FilaEncadeada<Integer> tempA = new FilaEncadeada<>();
        FilaEncadeada<Integer> tempB = new FilaEncadeada<>();

        while (!A.vazia() || !B.vazia()) {
            if (!A.vazia()) {
                int x = A.desenfileirar();
                C.enfileirar(x);
                tempA.enfileirar(x);
            }
            if (!B.vazia()) {
                int y = B.desenfileirar();
                C.enfileirar(y);
                tempB.enfileirar(y);
            }
        }
        while (!tempA.vazia()) A.enfileirar(tempA.desenfileirar());
        while (!tempB.vazia()) B.enfileirar(tempB.desenfileirar());

        return C;
    }

   
    public static boolean iguais(Fila<String> A, Fila<String> B) {
        if (A.tamanho() != B.tamanho()) return false;
        boolean iguais = true;
        int n = A.tamanho();
        FilaEncadeada<String> tempA = new FilaEncadeada<>();
        FilaEncadeada<String> tempB = new FilaEncadeada<>();

        for (int i = 0; i < n; i++) {
            String a = A.desenfileirar();
            String b = B.desenfileirar();
            if (!a.equals(b)) iguais = false;
            tempA.enfileirar(a);
            tempB.enfileirar(b);
        }
        while (!tempA.vazia()) A.enfileirar(tempA.desenfileirar());
        while (!tempB.vazia()) B.enfileirar(tempB.desenfileirar());

        return iguais;
    }

    
    public static void removerDuplicados(Fila<Integer> fila) {
        Set<Integer> vistos = new HashSet<>();
        int n = fila.tamanho();
        for (int i = 0; i < n; i++) {
            int x = fila.desenfileirar();
            if (!vistos.contains(x)) {
                vistos.add(x);
                fila.enfileirar(x);
            }
        }
    }

    
    public static void simularBanco(List<Cliente> clientes) {
        FilaEncadeada<Cliente> fila = new FilaEncadeada<>();
        for (Cliente c : clientes) fila.enfileirar(c);

        int tempoTotal = 0;
        int atendidos = 0;
        System.out.println("Ordem de atendimento:");
        while (!fila.vazia()) {
            Cliente c = fila.desenfileirar();
            System.out.println(c.nome + " (tempo=" + c.tempoAtendimento + ")");
            tempoTotal += c.tempoAtendimento;
            atendidos++;
        }
        System.out.println("Tempo médio: " + (tempoTotal / (double) atendidos));
    }

    public static class Cliente {
        String nome;
        int tempoAtendimento;
        public Cliente(String nome, int tempo) {
            this.nome = nome;
            this.tempoAtendimento = tempo;
        }
    }

    
    public static Fila<Evento> mesclarEventos(Fila<Evento> A, Fila<Evento> B) {
        FilaEncadeada<Evento> C = new FilaEncadeada<>();
        while (!A.vazia() && !B.vazia()) {
            Evento a = A.primeiro();
            Evento b = B.primeiro();
            if (a.tempo <= b.tempo) C.enfileirar(A.desenfileirar());
            else C.enfileirar(B.desenfileirar());
        }
        while (!A.vazia()) C.enfileirar(A.desenfileirar());
        while (!B.vazia()) C.enfileirar(B.desenfileirar());
        return C;
    }

    public static class Evento {
        String nome;
        int tempo;
        public Evento(String nome, int tempo) {
            this.nome = nome;
            this.tempo = tempo;
        }
        public String toString() { return nome+"("+tempo+")"; }
    }

    
    public static List<String> gerarBinarios(int N) {
        List<String> resultado = new ArrayList<>();
        FilaEncadeada<String> fila = new FilaEncadeada<>();
        fila.enfileirar("1");

        for (int i = 1; i <= N; i++) {
            String s = fila.desenfileirar();
            resultado.add(s);
            fila.enfileirar(s + "0");
            fila.enfileirar(s + "1");
        }
        return resultado;
    }

   
    public static Fila<Integer> mesclarOrdenadas(Fila<Integer> A, Fila<Integer> B) {
        FilaEncadeada<Integer> C = new FilaEncadeada<>();
        while (!A.vazia() && !B.vazia()) {
            if (A.primeiro() <= B.primeiro()) C.enfileirar(A.desenfileirar());
            else C.enfileirar(B.desenfileirar());
        }
        while (!A.vazia()) C.enfileirar(A.desenfileirar());
        while (!B.vazia()) C.enfileirar(B.desenfileirar());
        return C;
    }

   
    public static <T> void espelharFila(Fila<T> fila) {
        int n = fila.tamanho();
        FilaEncadeada<T> copia = new FilaEncadeada<>();
        for (int i = 0; i < n; i++) {
            T x = fila.desenfileirar();
            fila.enfileirar(x);
            copia.enfileirar(x);
        }
        while (!copia.vazia()) fila.enfileirar(copia.desenfileirar());
    }
}

