import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        /*
        System.out.printf("Hello and welcome!"); // остается на линии, до /n

        Scanner scanner = new Scanner(System.in);
        int d = scanner.nextInt(); // Scanf
        String s = scanner.nextLine();
        scanner.nextLine();

        int n = 52;
        int m = 5;
        System.out.println("n: "+n);    // спускается автоматически
        System.out.print("m: "+m+"\n");      // остается
        System.out.println("Delaem \"girshaim\"");*/

        //1
        BankAccount a1 = new BankAccount("Bob",1000000000);
        BankAccount a2 = new BankAccount("KIr Al", 999999999);

        //2
        System.out.println("a1 id: " + a1.getAccountId());
        System.out.println("a2 id: " + a2.getAccountId());

        //3
        boolean result = a1.deposit(500);
        System.out.println("Deposit 500 to a1: " + result + ", balance: " + a1.getBalance());

        //4
        result = a2.withdraw(200);
        System.out.println("Withdraw 200 from a2: " + result + ", balance: " + a2.getBalance());

        //5
        result = a1.transferTo(a2, 300);
        System.out.println("Transfer 300 from a1 to a2: " + result);
        System.out.println("a1 balance: " + a1.getBalance());
        System.out.println("a2 balance: " + a2.getBalance());

        //6
        double before = a2.getBalance();
        result = a2.withdraw(2000000000);
        System.out.println("Withdraw 2000000000 from a2: " + result);
        System.out.println("Balance unchanged: " + (before == a2.getBalance()));

        //7
        System.out.println(a1.getAccountInfo());
        System.out.println(a2.getAccountInfo());

        //8
        System.out.println("Total accounts: " + BankAccount.getTotalAccounts());

        //9
        int expectedId = BankAccount.getNextAccountId();
        System.out.println("Next account id: " + expectedId);
        BankAccount a3 = new BankAccount("Noam");
        System.out.println("a3 id: " + a3.getAccountId());
        System.out.println("Ids match: " + (expectedId == a3.getAccountId()));

        //10
        result = a1.deposit(-50);
        System.out.println("Deposit -50: " + result + ", balance: " + a1.getBalance());
        result = a1.transferTo(a1, 100);
        System.out.println("Transfer to itself: " + result + ", balance: " + a1.getBalance());

        //11
        Bank b = new Bank("BankORLI",14);
        b.setAccounts(a1,a2);
        System.out.println(b.getBankInfo());
        System.out.println("Total balance: " + b.getTotalBalance());
    }
}