import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        float balance = 0;
        boolean run = true;

        while (run) {
            System.out.println("""
                    Welcome to the ATM, what would you like to do?
                        1) Withdraw
                        2) Deposit
                        3) Check Balance
                        4) Exit
                    """
            );
            int choice = scan.nextInt();
                if (choice == 1) {
                    System.out.println("Please enter the amount you would like to withdraw:");
                    float withdrawAmount = scan.nextFloat();
                    // verify num
                    if (withdrawAmount > balance) {
                        System.out.println("Insufficient balance");
                    } else {
                        balance -= withdrawAmount;
                    }
                } else if (choice == 2) {
                    System.out.println("Please enter your deposit amount:");
                    // verify number
                    float depositAmount = scan.nextFloat();
                    balance += depositAmount;
                } else if (choice == 3) {
                    System.out.println("Your current balance is: $" + balance);
                } else run = false;
        }
        System.out.println("Thank you for using our ATM services. Have a good day!");
    }
}