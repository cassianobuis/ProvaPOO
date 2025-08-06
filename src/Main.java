import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Cliente cliente;
        cliente= new Cliente();
        System.out.println("nome do cliente: ");
        cliente.setNome(input.next());
        System.out.println("cpf do cliente: ");
        cliente.setCpf(input.next());
        System.out.println("cnpj do cliente: ");
        cliente.setCnpj(input.next());

        System.out.println("nome: " + cliente.getNome());
        System.out.println("cpf: " + cliente.getCpf());
        System.out.println("cnpj: " + cliente.getCnpj());

        ContaBancaria contaBancaria = new ContaBancaria();
        System.out.println("numero da conta: ");
        contaBancaria.numero = input.nextInt();
        System.out.println("saldo do cliente: ");
        contaBancaria.saldo = input.nextDouble();
        System.out.println("limite do cliente: ");
        contaBancaria.limite = input.nextDouble();



        Scanner sc = new Scanner(System.in);
        ContaBancaria contaBancaria1 = new ContaBancaria();
        System.out.println("saldo do cliente: " );
        contaBancaria1.saldo = sc.nextDouble();
        System.out.println("Quanto deseja sacar: ");
        contaBancaria1.sacar(sc.nextDouble());
        System.out.println("Saldo atual: " + contaBancaria1.saldo);

        //contaespecial

        ContaEspecial contaEspecial1 = new ContaEspecial();
        System.out.println("saldo do cliente: ");
        contaEspecial1.saldo = sc.nextDouble();
        System.out.println("Quanto deseja sacar: ");
        contaEspecial1.sacar(sc.nextDouble());
        System.out.println("Saldo atual: " + contaEspecial1.aplicarTaxaJuros());
    }
}