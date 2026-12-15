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
			System.out.println("No accounts found");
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
			System.out.println("No active accounts found");
		}
	}

	void createAccount(int accountNumber, String customerName, long phoneNumber, String accountType,
			double initialBalance) {

		if (accountCount >= accounts.length) {
			System.out.println("Account storage is full");
		} else if (findAccount(accountNumber) != null) {
			System.out.println("Account number already exists");
		} else if (customerName == null || customerName.trim().isEmpty()) {
			System.out.println("Invalid customer name");
		} else if (phoneNumber <= 0) {
			System.out.println("Invalid phone number");
		} else if (initialBalance < 0) {
			System.out.println("Initial balance cannot be negative");
		} else if (accountType == null || accountType.trim().isEmpty()) {
			System.out.println("Invalid account type");
		} else {
			BankAccount account = new BankAccount(accountNumber, customerName, phoneNumber, accountType, initialBalance,
					true);

			accounts[accountCount] = account;
			accountCount++;

			System.out.println("Account created successfully!");
		}
	}

	void depositMoney(int accountNumber, double money) {

		BankAccount account = findAccount(accountNumber);

		if (account == null) {
			System.out.println("Account not found");
		} else if (!account.isActive) {
			System.out.println("Account is closed");
		} else if (money <= 0) {
			System.out.println("Invalid deposit amount");
		} else {
			account.balance += money;
			System.out.println("Transaction completed successfully");
		}
	}

	void withdrawMoney(int accountNumber, double money) {

		BankAccount account = findAccount(accountNumber);

		if (account == null) {
			System.out.println("Account not found");
		} else if (!account.isActive) {
			System.out.println("Account is closed");
		} else if (money <= 0) {
			System.out.println("Invalid withdrawal amount");
		} else if (money > account.balance) {
			System.out.println("Insufficient balance");
		} else {
			account.balance -= money;
			System.out.println("Transaction completed successfully");
		}
	}

	void checkBalance(int accountNumber) {

		BankAccount account = findAccount(accountNumber);

		if (account == null) {
			System.out.println("Account not found");
		} else if (!account.isActive) {
			System.out.println("Account is closed");
		} else {
			System.out.println("Account number : " + account.accountNumber);
			System.out.println("Customer name  : " + account.customerName);
			System.out.println("Balance        : " + account.balance);
		}
	}

	void updateCustomerDetails(int accountNumber, String customerName) {

		BankAccount account = findAccount(accountNumber);

		if (account == null) {
			System.out.println("Account not found");
		} else if (!account.isActive) {
			System.out.println("Account is closed");
		} else if (customerName == null || customerName.trim().isEmpty()) {
			System.out.println("Invalid customer name");
		} else {
			account.customerName = customerName;
			System.out.println("Customer name updated successfully");
		}
	}

	void updateCustomerDetails(int accountNumber, long phoneNumber) {

		BankAccount account = findAccount(accountNumber);

		if (account == null) {
			System.out.println("Account not found");
		} else if (!account.isActive) {
			System.out.println("Account is closed");
		} else if (phoneNumber <= 0) {
			System.out.println("Invalid phone number");
		} else {
			account.phoneNumber = phoneNumber;
			System.out.println("Phone number updated successfully");
		}
	}

	void updateCustomerDetails(int accountNumber, String customerName, long phoneNumber) {

		BankAccount account = findAccount(accountNumber);

		if (account == null) {
			System.out.println("Account not found");
		} else if (!account.isActive) {
			System.out.println("Account is closed");
		} else if (customerName == null || customerName.trim().isEmpty() || phoneNumber <= 0) {
			System.out.println("Invalid customer details");
		} else {
			account.customerName = customerName;
			account.phoneNumber = phoneNumber;
			System.out.println("Customer details updated successfully");
		}
	}

	void closeAccount(int accountNumber) {

		BankAccount account = findAccount(accountNumber);

		if (account == null) {
			System.out.println("Account not found");
		} else if (!account.isActive) {
			System.out.println("Account is already closed");
		} else {
			account.isActive = false;
			System.out.println("Account closed successfully");
		}
	}

	void activateAccount(int accountNumber) {

		BankAccount account = findAccount(accountNumber);

		if (account == null) {
			System.out.println("Account not found");
		} else if (account.isActive) {
			System.out.println("Account is already active");
		} else {
			account.isActive = true;
			System.out.println("Account activated successfully");
		}
	}

	void deleteAccount(int accountNumber) {

		BankAccount account = findAccount(accountNumber);

		if (account == null) {
			System.out.println("Account not found");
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

			System.out.println("Account deleted successfully");
		}
	}
}
