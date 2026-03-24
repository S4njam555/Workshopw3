package week3;
public class qno5{
	public static void main(String[] args) {
		childClass acc = new childClass();
		acc.accountNumber = 23110;
		acc.balance = 4533.34;
		acc.accountHolderName = "SanjamChaudhary";
		acc.accountHolderAddress = "Biratnagar";
		acc.Forprint();
		acc.depositMoney(155.69);
		acc.withdrawMoney(465.15);
	}
	}

	class childClass extends BankAccount{
	void depositMoney(double n) {
		balance += n;
		System.out.println("Deposited: "+ n);
		System.out.println("New Balance: "+ balance);
	}

	void withdrawMoney(double n) {
		balance -= n;
		System.out.println("Withdraw: "+ n);
		System.out.println("Naya Balance: "+ balance);
	}

}