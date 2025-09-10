package fila;

import java.util.*;

public class MainExercicios {
    public static void main(String[] args) {

        
        FilaEncadeada<Integer> f1 = new FilaEncadeada<>();
        for (int i = 1; i <= 5; i++) f1.enfileirar(i);
        Exercicios.rotacionar(f1, 2);
        System.out.print("Ex1 - Rotacionar: ");
        while (!f1.vazia()) System.out.print(f1.desenfileirar() + " ");
        System.out.println();

        
        FilaEncadeada<Integer> f2 = new FilaEncadeada<>();
        for (int i = 1; i <= 6; i++) f2.enfileirar(i);
        Exercicios.inverterPrimeirosK(f2, 3);
        System.out.print("Ex2 - Inverter primeiros 3: ");
        while (!f2.vazia()) System.out.print(f2.desenfileirar() + " ");
        System.out.println();

       
        FilaEncadeada<Integer> A = new FilaEncadeada<>();
        FilaEncadeada<Integer> B = new FilaEncadeada<>();
        for (int i = 1; i <= 3; i++) A.enfileirar(i);
        for (int i = 10; i <= 12; i++) B.enfileirar(i);
        Fila<Integer> C = Exercicios.intercalar(A, B);
        System.out.print("Ex3 - Intercalar: ");
        while (!C.vazia()) System.out.print(C.desenfileirar() + " ");
        System.out.println();

        
        FilaEncadeada<String> s1 = new FilaEncadeada<>();
        FilaEncadeada<String> s2 = new FilaEncadeada<>();
        s1.enfileirar("A"); s1.enfileirar("B");
        s2.enfileirar("A"); s2.enfileirar("B");
        System.out.println("Ex4 - Iguais: " + Exercicios.iguais(s1, s2));

       
        FilaEncadeada<Integer> f5 = new FilaEncadeada<>();
        f5.enfileirar(1); f5.enfileirar(2); f5.enfileirar(1); f5.enfileirar(3);
        Exercicios.removerDuplicados(f5);
        System.out.print("Ex5 - Remover duplicados: ");
        while (!f5.vazia()) System.out.print(f5.desenfileirar() + " ");
        System.out.println();

       
        List<Exercicios.Cliente> clientes = Arrays.asList(
                new Exercicios.Cliente("Ana", 5),
                new Exercicios.Cliente("Beto", 3),
                new Exercicios.Cliente("Carlos", 7)
        );
        System.out.println("Ex6 - Banco:");
        Exercicios.simularBanco(clientes);

        
        FilaEncadeada<Exercicios.Evento> e1 = new FilaEncadeada<>();
        FilaEncadeada<Exercicios.Evento> e2 = new FilaEncadeada<>();
        e1.enfileirar(new Exercicios.Evento("A", 1));
        e1.enfileirar(new Exercicios.Evento("C", 4));
        e2.enfileirar(new Exercicios.Evento("B", 2));
        e2.enfileirar(new Exercicios.Evento("D", 3));
        Fila<Exercicios.Evento> e3 = Exercicios.mesclarEventos(e1, e2);
        System.out.print("Ex7 - Mesclar eventos: ");
        while (!e3.vazia()) System.out.print(e3.desenfileirar() + " ");
        System.out.println();

        
        System.out.println("Ex8 - Binários até 5: " + Exercicios.gerarBinarios(5));

        
        FilaEncadeada<Integer> ord1 = new FilaEncadeada<>();
        FilaEncadeada<Integer> ord2 = new FilaEncadeada<>();
        ord1.enfileirar(1); ord1.enfileirar(4); ord1.enfileirar(7);
        ord2.enfileirar(2); ord2.enfileirar(3); ord2.enfileirar(8);
        Fila<Integer> ord3 = Exercicios.mesclarOrdenadas(ord1, ord2);
        System.out.print("Ex9 - Mesclar ordenadas: ");
        while (!ord3.vazia()) System.out.print(ord3.desenfileirar() + " ");
        System.out.println();

       
        FilaEncadeada<String> f10 = new FilaEncadeada<>();
        f10.enfileirar("A"); f10.enfileirar("B"); f10.enfileirar("C");
        Exercicios.espelharFila(f10);
        System.out.print("Ex10 - Espelhar: ");
        while (!f10.vazia()) System.out.print(f10.desenfileirar() + " ");
        System.out.println();
    }
}