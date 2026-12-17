package banking_management;

public class BankSearch {

	void searchAccount(BankOperations operations, int accountNumber) {
		BankAccount account = operations.findAccount(accountNumber);
		if (account == null) {
			System.out.println("\nAccount not Found\n");
		} else {
			account.displayAccountDetails();
		}
	}

	void searchAccount(BankOperations operations, String customerName) {
		boolean found = false;
		for (int i = 0; i < operations.accountCount; i++) {
			if (operations.accounts[i].customerName.equalsIgnoreCase(customerName)) {
				operations.accounts[i].displayAccountDetails();
				found = true;
			}
		}
		if (!found) {
			System.out.println("\nAccount not found\n");
		}
	}

	void searchAccount(String accountType, BankOperations operations) {
		boolean found = false;
		for (int i = 0; i < operations.accountCount; i++) {
			if (operations.accounts[i].accountType.equalsIgnoreCase(accountType)) {
				operations.accounts[i].displayAccountDetails();
				found = true;
			}
		}
		if (!found) {
			System.out.println("\nAccount not found\n");
		}
	}
}
