
package com.app.process;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

record Account(String name, String accno, double balance) { }

record Beneficiary(String accname, String accno){

	public boolean isBene(String name) {
		return (name!=null && !name.isEmpty() && accname.equals(name));
	}
}
public class TransactionProcessing {
	
	public static Account[] fundTransfer(Account acc, Account toacc, double amt) {
		if(acc.balance()<amt) {
			System.out.println("Insufficient balance");
			return null;
		}else {
			Account accUpdated=new Account(acc.name(),acc.accno(),acc.balance()-amt);
			Account toaccUpdated=new Account(toacc.name(),toacc.accno(),toacc.balance()+amt);
			System.out.println("Fund Transfer is done");
			Account[] updates= {accUpdated, toaccUpdated};
			return updates;
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("This is test with maven");
		
		Scanner sc=new Scanner(System.in);
		Account acc=new Account("poojitha","98488686", 5000);
		Beneficiary bene1=new Beneficiary(acc.name(),acc.accno());
		var status1=bene1.isBene("poojitha");
		System.out.println("Is "+acc.name()+" beneficiary valid?: "+status1);
		
		Account acc2=new Account("sri","98488687", 3000);
		Beneficiary bene2=new Beneficiary(acc2.name(),acc2.accno());
		var status2=bene2.isBene("sri");
		System.out.println("Is "+acc2.name()+" beneficiary valid?: "+status2);
		
		System.out.println(acc.balance());
		System.out.println(acc2.balance());
		
		System.out.println("Enter amount to be transferred: ");
		int k=sc.nextInt();
		System.out.println("Transferring from "+acc.name()+" to "+acc2.name());
		Account[] updates=fundTransfer(acc,acc2,k);
		
		if (updates != null) {
            acc = updates[0];
            acc2 = updates[1];
            System.out.println(acc.balance());
    		System.out.println(acc2.balance());
        }
		
//		List<Account> list=new ArrayList<>();
//		list.add(acc);
//		list.add(acc2);
//		Map<Account, String> accountMap = list.stream().collect(Collectors.toMap(a->a, a->a.accno()));
//		accountMap.forEach((k, v) -> System.out.println("Account: " + k + ", AccNo: " + v));
	}

}
