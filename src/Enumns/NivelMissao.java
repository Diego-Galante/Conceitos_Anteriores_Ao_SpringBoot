package Enumns;

public enum NivelMissao {
    D("Fácil",1),
    C("Confortável",2),
    B("Razoável",3),
    A("Complicado",4),
    S("Díficil",5);

    private String descricao;
    private int dificuldade;

    NivelMissao(String descricao, int dificuldade) {
        this.descricao = descricao;
        this.dificuldade = dificuldade;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public int getDificuldade() {
        return dificuldade;
    }

    public void setDificuldade(int dificuldade) {
        this.dificuldade = dificuldade;
    }
}
