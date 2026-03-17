public class Gerente extends Funcionario {
    String setor;

    public Gerente(String nome, double salario , String setor){
        super(nome, salario);
        this.setor = setor;
    }

    public void dados(){
        System.out.println("Nome: " + nome);
        System.out.println("Salario: " + salario);
        System.out.println("Setor: " + setor);
    }
}
