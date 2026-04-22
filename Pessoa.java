package SistemaFuncionarios;

public class Pessoa {
    private String nome;
    private String cpf;

    public Pessoa(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }

    public Pessoa(String nome) {
        this.nome = nome;
        this.cpf= "não informado";
    }


    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setNome(String nome) {
        if (nome != null) {
            this.nome = nome;
        } else {
            System.out.println("invalido");
        }
    }

    public void setCpf(String cpf) {
        if (cpf != null) {
            this.cpf = cpf;
        } else {
            System.out.println("campo obrigatŕio");
        }
    }
    public void mostrarDadosPessoa(){
        System.out.println("Nome: " + this.nome);
        System.out.println("cpf: " + this.cpf);
    }
}
