import java.util.ArrayList;
import java.util.Scanner;

class BankAccount{
    String account;
    int balance;
    BankAccount(String w, int d){
        this.account = w;
        this.balance = d;
    }

    public void deposit(int amount){
        this.balance +=amount;
    }
    public void withdraw(int amount){
        if(amount <= balance ){
            this.balance -= amount;
        }

    }
}
public class Task5 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("How many account money");
        int a = in.nextInt();
        BankAccount account = new BankAccount("DEF", a);
        System.out.println("How many operations?");
        int c = in.nextInt();
        for(int i =0;i<c;i++){
            String operation = in.next();
            int p = in.nextInt();
            if(operation.equals("deposit") ){
                account.deposit(p);
            }else if(operation.equals("withdraw")){
                account.withdraw(p);
            }
        }
        System.out.println(account.balance);
    }
}
