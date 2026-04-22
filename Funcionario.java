package SistemaFuncionarios;

public class Funcionario extends Pessoa {
    private String funcao;
    private double salario;
    private String telefone;
    private String email;
    private String endereco;

    public Funcionario(String nome, String cpf, String funcao, double salario, String telefone, String email, String endereco) {
        super(nome, cpf);
        this.funcao = funcao;
        this.email = email;
        this.endereco = endereco;
        this.telefone = telefone;
        this.salario = salario;
    }

        public String getFuncao () {
            return funcao;
        }

        public String getTelefone () {
            return telefone;
        }

        public String getEmail () {
            return email;
        }

        public String getEndereco () {
            return endereco;
        }

        public double getSalario () {
            return salario = 8000.00;
        }


        public void setFuncao (String funcao){
            if (funcao != null) {
                this.funcao = funcao;
            } else {
                System.out.println("Campo deve ser preenchido");
            }
        }

        public void setEmail (String email) {
            if (email != null) {
                this.email = email;
            } else {
                System.out.println("Campo deve ser preenchido");
            }
        }
        public void setSalario(double salario){
        if(salario >0){
            this.salario = salario;
        }else{
            System.out.println("Campo deve ser preenchido");
        }
        }
        public void setTelefone(String telefone){
        if(telefone != null){
            this.telefone = telefone;
        }else{
            System.out.println("Campo deve ser preenchido");
        }
        }
        public void setEndereco(String endereco){
        if(endereco != null){
            this.endereco = endereco;
        }else{
            System.out.println("Campo deve ser preenchido");
        }
        }
        public void mostrarDadosFuncionario(){
            System.out.println("funcao "+ this.funcao);
            System.out.println("salario "+ this.salario);
            System.out.println("telefone "+ this.telefone);
            System.out.println("email "+ this.email);
            System.out.println("endereço "+ this.endereco);
        }

        }







