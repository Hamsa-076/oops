import java.util.Scanner;

public class predefinedmethods {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 2 number");
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("Max number is "+Math.max(a,b));
        System.out.println("Min number is "+Math.min(a,b));
        System.out.println("Absolute number is "+Math.abs(a));
        System.out.println("Absolute number is "+Math.abs(b));
        System.out.println("Square root number is"+Math.sqrt(a));
        System.out.println("Square root number is"+Math.sqrt(b));
        System.out.println("Added number is "+Math.addExact(a,b));
    }
}
