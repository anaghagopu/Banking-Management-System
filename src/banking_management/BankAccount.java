package banking_management;

public class BankAccount {
	int accountNumber;
	String customerName;
	long phoneNumber;
	String accountType;
	double balance;
	boolean isActive;

	public BankAccount(int accountNumber, String customerName, long phoneNumber, String accountType, double balance,
			boolean isActive) {
		this.accountNumber = accountNumber;
		this.customerName = customerName;
		this.phoneNumber = phoneNumber;
		this.accountType = accountType;
		this.balance = balance;
		this.isActive = isActive;
	}

	void displayAccountDetails() {
		System.out.println("\nAccount number : " + accountNumber);
		System.out.println("Customer name  : " + customerName);
		System.out.println("Phone number   : " + phoneNumber);
		System.out.println("Account type   : " + accountType);
		System.out.println("Balance        : " + balance);
		System.out.println("Is active      : " + isActive + "\n");
	}
}
