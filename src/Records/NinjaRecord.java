package Records;

public record NinjaRecord(String nome, String email, int telefone) {

    //Todos os atributos são FINAL por padrao
    //não tem SETTER
    //Os getters são colocados como "nome" por exemplo e não "getNome"

    public String emailCaixaAlta(){
        return email.toUpperCase();
    }
}
