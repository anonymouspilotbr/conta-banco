import java.util.Scanner;

public class ContaTerminal{
    public static void main(String[] args) {
        private int numeroConta;
        private String agencia;
        private String nomeCliente;
        private float saldo;
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o nome do cliente: ");
        nomeCliente = sc.nextLine();
        System.out.println("Digite o número da conta: ");
        numeroConta = sc.nextInt();
        System.out.println("Digite o número da agência: ");
        agencia = sc.nextLine();
        System.out.println("Digite o saldo: ");
        saldo = sc.nextFloat();

        System.out.println("Olá, " + nomeCliente + ". Obrigado por criar uma conta em nosso banco. Sua agência é " + agencia + ", conta "+ numeroConta + ", e seu saldo de R$ " + saldo + " já está disponível para saque.");

        sc.close();
    }
}