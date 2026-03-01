package Records;

public class Main {
    static void main() {
        Ninja cadastro = new Ninja("Naruto","naruto@email.com",999999);
        System.out.println("Cadastro: " + cadastro);

        NinjaRecord cadastroRecord = new NinjaRecord("Sasuke","sasuke@email.com", 888888);
        System.out.println("CadastroRecord: " + cadastroRecord.emailCaixaAlta());
        System.out.println("CadastroRecord: " + cadastroRecord.nome());
    }
}
