package aula_07_08;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Livro lv = new Livro();
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("=== Cadastro de Livro ===");
            System.out.print("Digite o nome do livro: ");
            String nome = sc.nextLine().trim();

            System.out.print("Digite o nome do autor: ");
            String autor = sc.nextLine().trim();

            if (nome.isEmpty()) {
                System.out.println("Erro: Nome não pode estar vazio!");
                return;
            }
            lv.setNome(nome);

            System.out.print("Digite o número de páginas: ");
            if (sc.hasNextInt()) {
                lv.setIdade(sc.nextInt());
                lv.validar();

            } else {
                System.out.println("Erro: Digite um número válido válida!");
            }
        } catch (Exception e) {
            System.out.println("Erro ao processar dados!");
        } finally {
            sc.close();
        }
    }
}
