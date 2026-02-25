public class ContaCorrente {
    String numeroConta;
    String titular;
    String cpf;
    String agencia;
    double saldo;

    ContaCorrente(String numeroConta, String titular, String cpf, String agencia, double saldo) {
        this.numeroConta = numeroConta;
        this.titular = titular;
        this.cpf = cpf;
        this.agencia = agencia;
        this.saldo = saldo;
    }

    public void sacar(double valor){
        if(valor > 0 && saldo - valor >= 0){
            saldo -= valor;
            System.out.println("Saque Realizado");
            System.out.println("Saldo: R$" + saldo);
            System.out.println();
        }
        else{
            System.out.println("Saldo Insuficiente ou Valor Invalido");
        }
    }

    public void depositar(double valor){
        if(valor > 0){
            saldo += valor;
            System.out.println("Deposito Realizado");
            System.out.println("Saldo: R$" + saldo);
            System.out.println();
        }
        else{
            System.out.println("Valor Invalido");
        }
    }

    public void transferir(double valor, ContaCorrente destino){
        if(valor > 0 && saldo - valor >= 0){
            saldo -= valor;
            destino.saldo += valor;
            System.out.println("Transferencia Realizada");
            System.out.println("Saldo: R$" + saldo);
            System.out.println();
        }
        else{
            System.out.println("Saldo Insuficiente ou Valor Invalido");
        }
    }

}
