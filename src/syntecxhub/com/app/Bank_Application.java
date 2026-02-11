package syntecxhub.com.app;

import java.util.Scanner;

import syntecxhub.com.service_implement.Bank_Of_India;
import syntecxhub.com.service_provider.RBI;

public class Bank_Application {

		static
		{
			System.out.println("===============================================================");
			System.out.println("\t\tWelcome to Bank Of India");
			System.out.println("===============================================================");
		}
		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			RBI r = new Bank_Of_India();
			boolean flag = true ;
			
			while (flag) 
			{
				System.out.println("Enter 1 : Create Account");
				System.out.println("Enter 2 : Showing Account Details");
				System.out.println("Enter 3 : Deposit Money");
				System.out.println("Enter 4 : Withdrown Money");
				System.out.println("Enter 5 : Show Balance");
				System.out.println("Enter 6 : Update Details");
				System.out.println("Enter 7 : Exit");
				int ch = sc.nextInt();
				switch (ch) {
				case 1: r.createAccount();
					break;
				case 2 : r.viewAccountDetails();
					break;
				case 3 : r.depositeMoney();
					break;
				case 4 : r.withdrawMoney();
					break;
				case 5 : r.showBalance();
					break;
				case 6 : r.updateDetails();
					break;
				case 7 : System.exit(ch);
					break;
				default: 
					System.out.println("**************************************************************");
					System.out.println("Invalid input........");
					System.out.println("**************************************************************");
					break;
				}
			}
			sc.close();
		}
}
