package banking_management;

import java.util.Scanner;

public class BankApp {
	public static void main(String[] args) {
		int accountNumber;
		String customerName;
		long phoneNumber;
		String accountType;
		double balance;

		Scanner sc = new Scanner(System.in);
		BankOperations operations = new BankOperations();
		BankSearch search = new BankSearch();
		operations.loadSampleAccounts();
		int choice;
		do {
			System.out.println("1. Display All Accounts");
			System.out.println("2. Create Account");
			System.out.println("3. Deposit Money");
			System.out.println("4. Withdraw Money");
			System.out.println("5. Check Balance");
			System.out.println("6. Update Customer Details");
			System.out.println("7. Close Account");
			System.out.println("8. Activate Account");
			System.out.println("9. Delete Account");
			System.out.println("10. Search Account");
			System.out.println("11. Exit");

			System.out.println("Enter your choice: ");
			choice = sc.nextInt();

			switch (choice) {
			case 1:
				operations.displayAllAccounts();
				break;

			case 2:
				System.out.println("Enter account number: ");
				accountNumber = sc.nextInt();

				sc.nextLine();
				System.out.print("Enter your name: ");
				customerName = sc.nextLine();

				System.out.println("Enter your phone number: ");
				phoneNumber = sc.nextLong();

				System.out.println("Enter your account type: ");
				accountType = sc.next();

				System.out.println("Enter your initial balance: ");
				balance = sc.nextDouble();

				operations.createAccount(accountNumber, customerName, phoneNumber, accountType, balance);
				break;

			case 3:
				System.out.println("Enter your account number: ");
				accountNumber = sc.nextInt();

				System.out.println("Enter the amount you want to deposit: ");
				balance = sc.nextDouble();

				operations.depositMoney(accountNumber, balance);
				break;

			case 4:
				System.out.println("Enter your account number: ");
				accountNumber = sc.nextInt();

				System.out.println("Enter the amount you want to withdraw: ");
				balance = sc.nextDouble();

				operations.withdrawMoney(accountNumber, balance);
				break;

			case 5:
				System.out.println("Enter your account number: ");
				accountNumber = sc.nextInt();

				operations.checkBalance(accountNumber);
				break;

			case 6:
				System.out.println("1. Update customer name");
				System.out.println("2. Update phone number");
				System.out.println("3. Update both");

				System.out.println("Enter your choice: ");
				int updateChoice = sc.nextInt();

				System.out.println("Enter your account number: ");
				accountNumber = sc.nextInt();
				switch (updateChoice) {
				case 1:
					sc.nextLine();
					System.out.print("Enter new customer name: ");
					customerName = sc.nextLine();

					operations.updateCustomerDetails(accountNumber, customerName);
					break;

				case 2:
					System.out.println("Enter new phone number: ");
					phoneNumber = sc.nextLong();

					operations.updateCustomerDetails(accountNumber, phoneNumber);
					break;

				case 3:
					System.out.println("Enter new cumtomer name: ");
					customerName = sc.next();

					System.out.println("Enter new phone number: ");
					phoneNumber = sc.nextLong();

					operations.updateCustomerDetails(accountNumber, customerName, phoneNumber);
					break;

				default:
					System.out.println("Invalid choice. Please try again.");
				}
				break;

			case 7:
				System.out.println("Enter your account number: ");
				accountNumber = sc.nextInt();

				operations.closeAccount(accountNumber);
				break;

			case 8:
				System.out.println("Enter your account number: ");
				accountNumber = sc.nextInt();

				operations.activateAccount(accountNumber);
				break;

			case 9:
				System.out.println("Enter your account number: ");
				accountNumber = sc.nextInt();

				operations.deleteAccount(accountNumber);
				break;

			case 10:
				System.out.println("1. Search by account number");
				System.out.println("2. Search by customer name");
				System.out.println("3. Search by account type");

				System.out.println("Enter your choice: ");
				int searchChoice = sc.nextInt();

				switch (searchChoice) {
				case 1:
					System.out.println("Enter account name: ");
					accountNumber = sc.nextInt();

					search.searchAccount(operations, accountNumber);
					break;

				case 2:
					sc.nextLine();
					System.out.print("Enter customer name: ");
					customerName = sc.nextLine();

					search.searchAccount(operations, customerName);
					break;

				case 3:
					System.out.println("Enter account type: ");
					accountType = sc.next();

					search.searchAccount(accountType, operations);
					break;

				default:
					System.out.println("Invalid choice. Please try again.");
				}
				break;

			case 11:
				System.out.println("Thank you");
				break;

			default:
				System.out.println("Invalid choice. Please try again.");
			}
		} while (choice != 11);

		sc.close();
	}
}
