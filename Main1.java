package aula_07_08;

import java.util.Scanner;

public class Main1 {
    public static void main(String[] args) {
        Rpg pg= new Rpg();
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("=== Cadastro de Personagem ===");
            System.out.print("Digite o nome do Seu personagem: ");
            String nome = sc.nextLine().trim();
            if (nome.isEmpty()) {
                System.out.println("Erro: Nome não pode estar vazio!");
                return;
            }
            pg.setNome(nome);

            System.out.print("Digite o nível do seu personagem: ");
            if (sc.hasNextInt()) {
                int nivel = sc.nextInt();
                if (nivel <= 0) {
                    System.out.println("Erro: O nível deve ser maior que zero!");
                    return;
                }
                pg.setNivel(nivel);
                sc.nextLine(); // Consume newline
            } else {
                System.out.println("Erro: Digite um nível válido!");
                return;
            }

            System.out.print("Digite a classe do seu personagem: ");
            String classe = sc.nextLine().trim();
            if (classe.isEmpty()) {
                System.out.println("Erro: Classe não pode estar vazia!");
                return;
            }
            pg.setClasse(classe);

            System.out.print("Digite a vida do seu personagem: ");
            if (sc.hasNextInt()) {
                int vida = sc.nextInt();
                if (vida <= 0) {
                    System.out.println("Erro: A vida deve ser maior que zero!");
                    return;
                }
                pg.setVida(vida);
                try {
                    pg.validar();
                } catch (Exception e) {
                    System.out.println("Erro: " + e.getMessage());
                    return;
                }

                System.out.println("\nPersonagem criado com sucesso!");
                System.out.println("Nome: " + pg.getNome());
                System.out.println("Nível: " + pg.getNivel());
                System.out.println("Classe: " + pg.getClasse());
                System.out.println("Vida: " + pg.getVida());
            } else {
                System.out.println("Erro: Digite um valor de vida válido!");
                return;
            }
        } catch (Exception e) {
            System.out.println("Erro ao processar dados: " + e.getMessage());
        } finally {
            sc.close();
        }

    }
}
