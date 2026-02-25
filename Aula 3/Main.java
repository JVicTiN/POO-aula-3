public class Main {
    public static void main(String[] args) {
        
        ContaCorrente conta1 = new ContaCorrente("001", "Jose", "03573703178", "601", 5000);
        ContaCorrente conta2 = new ContaCorrente("002", "Osvaldo", "34205931395", "601", 350);

        conta1.depositar(300);
        conta1.sacar(1000);
        conta1.transferir(300, conta2);

        System.out.println("Saldo final conta1: " + conta1.saldo);
        System.out.println("Saldo final conta2: " + conta2.saldo);
        
    }
}
