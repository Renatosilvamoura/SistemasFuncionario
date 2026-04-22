package SistemaFuncionarios;

public class Gerente extends Funcionario {
    private double bonus;

    public Gerente(String nome, String cpf,String funcao, double salario, String telefone, String email, String endereco, double bonus ) {
        super(nome, cpf, funcao, salario, telefone, email, endereco);
        this.bonus = bonus;
    }
    public double getBonus(){
        return bonus + 8000;
    }
    public void setBonus(){
        if(bonus > 0){
            this.bonus = bonus;
        }else{
            System.out.println("opcional");
        }
    }
    public void mostrarDadosGerenete(){
        System.out.println("bonus "+ bonus);
    }

}
