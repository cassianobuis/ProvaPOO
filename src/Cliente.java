public class Cliente {
    String nome;
    String cpf;
    String cnpj;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;

    }
    public void exibirDados(){
        System.out.println("Nome do cliente: " + nome);
        System.out.println("CPF do cliente: " + cpf);
        System.out.println("CNPJ do cliente: " + cnpj);
    }
}
