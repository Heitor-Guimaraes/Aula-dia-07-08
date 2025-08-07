package aula_07_08;

public class Rpg {
    private String nome;
    private int nivel;
    private String classe;
    private int vida;

    public  Rpg(String nome, String classe, int vida, int nivel){
        this.nome = nome;
        this.classe = classe;
        this.vida = vida;
        this.nivel = nivel;
        System.out.println("Valores guardados com sucesso");
    }

    public Rpg() {
        
    }

    public String getClasse() {
        return classe;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        if (vida > 100 || vida <= 0) {
            throw new IllegalArgumentException("Valor de vida inválido: deve estar entre 1 e 100");
        }
        this.vida = vida;
    }

    public void setClasse(String classe) {
        this.classe = classe;
    }


    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        if (nivel < 1) {
            throw new IllegalArgumentException("Nível inválido");
        }
        this.nivel = nivel;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    public void Rpg(){

    }

    public void validar() {
    }
}
