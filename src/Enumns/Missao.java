package Enumns;

public class Missao {
    String nome;
    NivelMissao nivelMissao;

    public Missao(String nome, NivelMissao nivelMissao) {
        this.nome = nome;
        this.nivelMissao = nivelMissao;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public NivelMissao getNivelMissao() {
        return nivelMissao;
    }

    public void setNivelMissao(NivelMissao nivelMissao) {
        this.nivelMissao = nivelMissao;
    }

    public void exibirMissao() {
        System.out.println("Nome: " + this.nome + " Rank: " + this.nivelMissao + "(Descrição: " +nivelMissao.getDescricao() + " Dificuldade: " + nivelMissao.getDificuldade() + ")" );
    }
}
