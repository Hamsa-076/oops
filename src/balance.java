import java.util.Scanner;

class ATM
{
    Scanner sc = new Scanner(System.in);
    double balance = 2000;
    int deposit;
    int amount;
    void display(){
        System.out.println("Display bank balance "+balance);
    }
    void deposit(){
        System.out.println("Enter the amount");
        amount =sc.nextInt();
        balance=amount+balance;
        System.out.println("balance:"+balance);
    }
    void withdraw()
    {
        System.out.println("Enter the amount:");
        int withdraw=sc.nextInt();
        if(withdraw>balance)
        {
            System.out.println("Insufficient fund");
        }
        else
        {
            balance= balance - withdraw;
            System.out.println("withdrawed succesfully!!" + "total amount "+balance);
        }
    }
}
public class balance {
    public static void main(String[] args){
        ATM a=new ATM();
        a.display();
        a.deposit();
        a.withdraw();
    }
}
