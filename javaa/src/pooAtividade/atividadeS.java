package pooAtividade;

import java.util.*;
import java.util.stream.Collectors;

public class atividadeS {

    static class Pessoa {
        String nome;
        int idade;

        public Pessoa(String nome, int idade) {
            this.nome = nome;
            this.idade = idade;
        }

        public String toString() {
            return nome + " - " + idade + " anos";
        }
    }

    static class Pedido {
        int codigo;
        double valor;

        public Pedido(int codigo, double valor) {
            this.codigo = codigo;
            this.valor = valor;
        }
    }

    public static void main(String[] args) {

        // QUESTÃO 1
        List<Integer> numeros = Arrays.asList(4, 25, 32, 78, 45, 13, 10, 77, 58, 61, 52);

        List<Integer> pares = numeros.stream()
                .filter(x -> x % 2 == 0)
                .collect(Collectors.toList());

        System.out.println("1 - Números pares: " + pares);

        // QUESTÃO 2
        List<String> nomes = Arrays.asList("ana", "carlos", "maria");

        List<String> maiusculo = nomes.stream()
                .map(nome -> nome.toUpperCase())
                .collect(Collectors.toList());

        System.out.println("2 - Maiúsculo: " + maiusculo);

        // QUESTÃO 3
        List<Integer> lista = Arrays.asList(1, 2, 3, 4);

        System.out.print("3 - Dobro: ");
        lista.forEach(n -> System.out.print((n * 2) + " "));
        System.out.println();

        // QUESTÃO 4
        List<Integer> valores = Arrays.asList(4, 25, 32, 5, 45, 13, 8, 77, 58, 2, 52);

        long qtd = valores.stream()
                .filter(n -> n > 10)
                .count();

        System.out.println("4 - Maiores que 10: " + qtd);

        // QUESTÃO 5
        List<String> pessoas = Arrays.asList("Pedro", "Ana", "José", "Maria", "Antonia", "Augusto", "Carlos");

        List<String> letraA = pessoas.stream()
                .filter(nome -> nome.startsWith("A"))
                .sorted()
                .collect(Collectors.toList());

        System.out.println("5 - Começam com A: " + letraA);

        // QUESTÃO 6
        List<Integer> listaMaior = Arrays.asList(10, 20, 30, 5);

        int maior = listaMaior.stream()
                .max(Integer::compareTo)
                .get();

        System.out.println("6 - Maior número: " + maior);

        // QUESTÃO 7
        List<Integer> somaLista = Arrays.asList(1, 2, 3, 4, 5);

        int soma = somaLista.stream()
                .reduce(0, Integer::sum);

        System.out.println("7 - Soma total: " + soma);

        // QUESTÃO 8
        List<String> frutas = Arrays.asList("banana", "uva", "abacaxi", "kiwi", "morango");

        long maiores = frutas.stream()
                .filter(f -> f.length() > 5)
                .count();

        System.out.println("8 - Palavras com mais de 5 letras: " + maiores);

        // QUESTÃO 9
        List<Pessoa> cadastro = Arrays.asList(
                new Pessoa("Ana", 17),
                new Pessoa("Carlos", 20),
                new Pessoa("Maria", 25)
        );

        List<String> maioresIdade = cadastro.stream()
                .filter(p -> p.idade >= 18)
                .map(p -> p.nome)
                .collect(Collectors.toList());

        System.out.println("9 - Maiores de idade: " + maioresIdade);

        // QUESTÃO 10
        Map<Integer, List<Pessoa>> grupoIdade = cadastro.stream()
                .collect(Collectors.groupingBy(p -> p.idade));

        System.out.println("10 - Agrupado por idade: " + grupoIdade);

        // QUESTÃO 11
        List<Integer> repetidos = Arrays.asList(5, 3, 1, 2, 3, 4, 5);

        List<Integer> semRepetir = repetidos.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());

        System.out.println("11 - Sem repetir: " + semRepetir);

        // QUESTÃO 12
        List<Integer> positivos = Arrays.asList(1, 2, 3, 4);

        boolean teste = positivos.stream()
                .allMatch(n -> n > 0);

        System.out.println("12 - Todos positivos? " + teste);

        // QUESTÃO 13
        List<Pedido> pedidos = Arrays.asList(
                new Pedido(1, 100),
                new Pedido(2, 200),
                new Pedido(3, 50)
        );

        double total = pedidos.stream()
                .map(p -> p.valor)
                .reduce(0.0, Double::sum);

        System.out.println("13 - Valor total: " + total);

        // QUESTÃO 14
        List<Integer> nums = Arrays.asList(10, 20, 30, 40, 50);

        int segundo = nums.stream()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .get();

        System.out.println("14 - Segundo maior: " + segundo);

        // QUESTÃO 15
        List<String> linguagens = Arrays.asList("java", "python", "c", "javascript");

        Map<Integer, List<String>> tamanho = linguagens.stream()
                .collect(Collectors.groupingBy(String::length));

        System.out.println("15 - Agrupado por tamanho: " + tamanho);

        // QUESTÃO 16
        Map<Boolean, List<Pessoa>> divisao = cadastro.stream()
                .collect(Collectors.partitioningBy(p -> p.idade >= 18));

        System.out.println("16 - Separados por maioridade: " + divisao);
    }
}