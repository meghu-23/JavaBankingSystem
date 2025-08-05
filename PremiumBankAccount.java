package bankingSystem;

	class PremiumBankAccount extends BankAccount {

	    public PremiumBankAccount(String accountNo, String password, double initialBalance) {
	        super(accountNo, password, initialBalance);
	    }

	    
	    @Override
	    public void logout() {
	        super.logout();
	        System.out.println("Thank you for using Premium Banking Services!");
	    }
	}


