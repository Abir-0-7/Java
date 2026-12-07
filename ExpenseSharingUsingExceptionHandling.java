import java.util.Scanner;

public class ExpenseSharingUsingExceptionHandling {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int totalBill = scanner.nextInt();
        int members = scanner.nextInt();

        // TODO: Use a try block to divide totalBill by members
        // and print the amount each member has to pay.
        try{
            int x=totalBill/members;
            System.out.println("Each member pays: "+x);
        }

        // TODO: Catch ArithmeticException and print:
        // "Cannot divide expense among zero members"
        catch(ArithmeticException e){
            System.out.println("Cannot divide expense among zero members");
        }

        scanner.close();
    }
}