public class ContaEspecial extends ContaBancaria {
    double taxaJuros = 0.05;

    public double aplicarTaxaJuros(){
       this.saldo = this.saldo +( this.saldo * (this.taxaJuros));
        return this.saldo;

    }
}
