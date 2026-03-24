package week3;

public class qno7 {
	public static void main(String[] args) {
		
		newChild a = new newChild(4554556,45556.22,"SanjamChaudhary","Biratnagar");
		a.Forprint();
	}
}

class newChild extends BankAccount{
	
	public newChild(int accountNumber,
			double balance,
			String accountHolderName,
			String accountHolderAddress) {
		this.accountNumber = accountNumber;
		this.balance = balance;
		this.accountHolderName = accountHolderName;
		this.accountHolderAddress = accountHolderAddress;
	}
}