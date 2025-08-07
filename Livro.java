package aula_07_08;

import aula_06_08.Pessoa;

import java.util.Scanner;

public class Livro {
    private String nome;
    private int numeroPg;
    private String autor;

    public  Livro(String nome, int numeroPg){
        this.nome = nome;
        this.numeroPg = numeroPg;
        System.out.println("Nome e idade cadastrados com sucesso");
    }

    public Livro() {

    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return numeroPg;
    }

    public void setIdade(int idade) {
        this.numeroPg = idade;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void validar(){

        if (numeroPg <= 5 ){
            System.out.println("Número de páginas invalidas");
        }
        else{
            System.out.println("numero de páginas validadas e ja guardada no sistema");;
        }
    }
}
