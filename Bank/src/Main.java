import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        boolean isCycle = true;
        Scanner scanner = new Scanner(System.in);

        // Predefined account credentials
        long validAccountNo = 42708100001615L;
        int validPin = 1234;

        System.out.println("Welcome to Bank ");
        System.out.print("Please Enter Your Account No: ");
        long accountNo = scanner.nextLong();

        System.out.print("Please Enter Your PIN: ");
        int pin = scanner.nextInt();

        if (validAccountNo == accountNo && validPin == pin) {
            System.out.println("✅ Login Successful! Account No: " + accountNo);

            Account account = new Account();

            while (isCycle) {
                System.out.println("\nSelect Operation To Perform:");
                System.out.println("1. Show Account Balance");
                System.out.println("2. Add Balance");
                System.out.println("3. Withdraw An Amount");
                System.out.println("4. Show Account Transactions");
                System.out.println("5. Exit");

                int val = scanner.nextInt();

                switch (val) {
                    case 1:
                        account.showBalance();
                        break;
                    case 2:
                        System.out.print("Please Enter Amount To Deposit: ");
                        double depositAmount = scanner.nextDouble();
                        if (depositAmount > 0) {
                            System.out.println(account.depositAmount(depositAmount));
                        } else {
                            System.out.println("❌ Deposit amount must be greater than 0.");
                        }
                        break;
                    case 3:
                        System.out.print("Please Enter Amount To Withdraw: ");
                        double withdrawAmount = scanner.nextDouble();
                        if (withdrawAmount > 0) {
                            System.out.println(account.withdrawAmount(withdrawAmount));
                        } else {
                            System.out.println("❌ Withdrawal amount must be greater than 0.");
                        }
                        break;
                    case 4:
                        account.showTransactions();
                        break;
                    case 5:
                        isCycle = false;
                        System.out.println("👋 Thank you for banking with us!");
                        break;
                    default:
                        System.out.println("⚠️ Please choose a valid option!");
                        break;
                }
            }
        } else {
            System.out.println("❌ Invalid Account Number or PIN! Exiting...");
        }

        scanner.close();
    }
}
