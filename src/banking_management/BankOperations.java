package banking_management;

public class BankOperations {

	BankAccount[] accounts = new BankAccount[20];
	int accountCount = 0;

	void loadSampleAccounts() {

		accounts[accountCount++] = new BankAccount(1001, "Anagha", 9876543210L, "Savings", 25000, true);
		accounts[accountCount++] = new BankAccount(1002, "Rahul", 9876543211L, "Current", 45000, true);
		accounts[accountCount++] = new BankAccount(1003, "Meera", 9876543212L, "Savings", 18000, true);
		accounts[accountCount++] = new BankAccount(1004, "Arjun", 9876543213L, "Salary", 35000, true);
		accounts[accountCount++] = new BankAccount(1005, "Priya", 9876543214L, "Savings", 52000, true);
		accounts[accountCount++] = new BankAccount(1006, "Kiran", 9876543215L, "Current", 30000, true);
		accounts[accountCount++] = new BankAccount(1007, "Neha", 9876543216L, "Salary", 42000, true);
		accounts[accountCount++] = new BankAccount(1008, "Rohit", 9876543217L, "Savings", 15000, true);
		accounts[accountCount++] = new BankAccount(1009, "Diya", 9876543218L, "Current", 60000, true);
		accounts[accountCount++] = new BankAccount(1010, "Akash", 9876543219L, "Savings", 28000, true);
	}

	BankAccount findAccount(int accountNumber) {

		for (int i = 0; i < accountCount; i++) {

			if (accounts[i].accountNumber == accountNumber) {
				return accounts[i];
			}
		}

		return null;
	}

	void displayAllAccounts() {

		if (accountCount == 0) {
			System.out.println("\nNo accounts found\n");
			return;
		}

		int count = 0;

		for (int i = 0; i < accountCount; i++) {

			if (accounts[i].isActive) {
				accounts[i].displayAccountDetails();
				count++;
			}
		}

		if (count == 0) {
			System.out.println("\nNo active accounts found\n");
		}
	}

	void createAccount(int accountNumber, String customerName, long phoneNumber, String accountType,
			double initialBalance) {

		if (accountCount >= accounts.length) {
			System.out.println("\nAccount storage is full\n");
		} else if (findAccount(accountNumber) != null) {
			System.out.println("Account number already exists\n");
		} else if (customerName == null || customerName.trim().isEmpty()) {
			System.out.println("\nInvalid customer name\n");
		} else if (phoneNumber <= 0) {
			System.out.println("\nInvalid phone number\n");
		} else if (initialBalance < 0) {
			System.out.println("\nInitial balance cannot be negative\n");
		} else if (accountType == null || accountType.trim().isEmpty()) {
			System.out.println("\nInvalid account type\n");
		} else {
			BankAccount account = new BankAccount(accountNumber, customerName, phoneNumber, accountType, initialBalance,
					true);

			accounts[accountCount] = account;
			accountCount++;

			System.out.println("\nAccount created successfully!\n");
		}
	}

	void depositMoney(int accountNumber, double money) {

		BankAccount account = findAccount(accountNumber);

		if (account == null) {
			System.out.println("\nAccount not found\n");
		} else if (!account.isActive) {
			System.out.println("\nAccount is closed\n");
		} else if (money <= 0) {
			System.out.println("\nInvalid deposit amount\n");
		} else {
			account.balance += money;
			System.out.println("\nTransaction completed successfully!\n");
		}
	}

	void withdrawMoney(int accountNumber, double money) {

		BankAccount account = findAccount(accountNumber);

		if (account == null) {
			System.out.println("\nAccount not found\n");
		} else if (!account.isActive) {
			System.out.println("\nAccount is closed\n");
		} else if (money <= 0) {
			System.out.println("\nInvalid withdrawal amount\n");
		} else if (money > account.balance) {
			System.out.println("\nInsufficient balance\n");
		} else {
			account.balance -= money;
			System.out.println("\nTransaction completed successfully!\n");
		}
	}

	void checkBalance(int accountNumber) {

		BankAccount account = findAccount(accountNumber);

		if (account == null) {
			System.out.println("\nAccount not found\n");
		} else if (!account.isActive) {
			System.out.println("\nAccount is closed\n");
		} else {
			System.out.println("\nAccount number : " + account.accountNumber);
			System.out.println("Customer name  : " + account.customerName);
			System.out.println("Balance        : " + account.balance + "\n");
		}
	}

	void updateCustomerDetails(int accountNumber, String customerName) {

		BankAccount account = findAccount(accountNumber);

		if (account == null) {
			System.out.println("\nAccount not found\n");
		} else if (!account.isActive) {
			System.out.println("\nAccount is closed\n");
		} else if (customerName == null || customerName.trim().isEmpty()) {
			System.out.println("\nInvalid customer name\n");
		} else {
			account.customerName = customerName;
			System.out.println("\nCustomer name updated successfully!\n");
		}
	}

	void updateCustomerDetails(int accountNumber, long phoneNumber) {

		BankAccount account = findAccount(accountNumber);

		if (account == null) {
			System.out.println("\nAccount not found\n");
		} else if (!account.isActive) {
			System.out.println("\nAccount is closed\n");
		} else if (phoneNumber <= 0) {
			System.out.println("\nInvalid phone number\n");
		} else {
			account.phoneNumber = phoneNumber;
			System.out.println("\nPhone number updated successfully!\n");
		}
	}

	void updateCustomerDetails(int accountNumber, String customerName, long phoneNumber) {

		BankAccount account = findAccount(accountNumber);

		if (account == null) {
			System.out.println("\nAccount not found\n");
		} else if (!account.isActive) {
			System.out.println("\nAccount is closed\n");
		} else if (customerName == null || customerName.trim().isEmpty() || phoneNumber <= 0) {
			System.out.println("\nInvalid customer details\n");
		} else {
			account.customerName = customerName;
			account.phoneNumber = phoneNumber;
			System.out.println("\nCustomer details updated successfully!\n");
		}
	}

	void deactiavteAccount(int accountNumber) {

		BankAccount account = findAccount(accountNumber);

		if (account == null) {
			System.out.println("\nAccount not found\n");
		} else if (!account.isActive) {
			System.out.println("\nAccount is already deactivated\n");
		} else {
			account.isActive = false;
			System.out.println("\nAccount deactivated successfully!\n");
		}
	}

	void activateAccount(int accountNumber) {

		BankAccount account = findAccount(accountNumber);

		if (account == null) {
			System.out.println("\nAccount not found\n");
		} else if (account.isActive) {
			System.out.println("\nAccount is already active\n");
		} else {
			account.isActive = true;
			System.out.println("\nAccount activated successfully!\n");
		}
	}

	void deleteAccount(int accountNumber) {

		BankAccount account = findAccount(accountNumber);

		if (account == null) {
			System.out.println("\nAccount not found\n");
		} else {

			int index = -1;

			for (int i = 0; i < accountCount; i++) {
				if (accounts[i].accountNumber == accountNumber) {
					index = i;
					break;
				}
			}

			for (int i = index; i < accountCount - 1; i++) {
				accounts[i] = accounts[i + 1];
			}

			accounts[accountCount - 1] = null;
			accountCount--;

			System.out.println("\nAccount deleted successfully!\n");
		}
	}
}
