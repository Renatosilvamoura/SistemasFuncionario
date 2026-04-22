package SistemaFuncionarios;

public class MainSistemaFuncionarios {
    public static void main(String[] args) {
        Pessoa pessoa = new Pessoa("Renato", "xxxxxxxxxxxxxxxxxxx");
        Funcionario funcionario = new Funcionario("Renato","xxxxxxxxxxx", "Operador", 8000, "xxxxxxxxxxxxxx", "email@gmail.com", "Qr200 conjunto p casa00");
    Gerente gerente = new Gerente("Gustavo", "xxxxxxxxxxxxxx", "gerente",8000, "333333333333333333", "gerenete@gmail.com", "quadra 100 casa 10", 70.000);
    pessoa.mostrarDadosPessoa();
    funcionario.mostrarDadosFuncionario();
        System.out.println(gerente.getBonus());
    gerente.mostrarDadosGerenete();
    }
}
