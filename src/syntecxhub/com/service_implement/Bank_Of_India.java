package syntecxhub.com.service_implement;

import java.util.Scanner;

import syntecxhub.com.model.Account;
import syntecxhub.com.service_provider.RBI;

public class Bank_Of_India implements RBI{

	Account ac = null ;
	Scanner sc = new Scanner(System.in);
	// creating account
	public void createAccount() 
	{
		System.out.println("**************************************************************");
		System.out.println("\t Welcome to Account Opening Section");
		System.out.println("**************************************************************");
		ac = new Account();
		System.out.println("Enter Account Number to Ragister : ");
		ac.setAcno(sc.nextInt());
		System.out.println("Enter Account Holder Name : ");
		ac.setName(sc.next()+sc.nextLine());
		System.out.println("Enter Your Address : ");
		ac.setAddress(sc.next()+sc.nextLine());
		System.out.println("Enter Your Adhar Number : ");
		ac.setAdharNo(sc.nextLong());
		System.out.println("Enter Your Pancard Number : ");
		ac.setPanNo(sc.next());
		System.out.println("Enter Your Mobile Number : ");
		ac.setMobileNo(sc.nextLong());
		System.out.println("Enter Your Gender : ");
		ac.setGender(sc.next());
		System.out.println("Enter the Opening Balance : ");
		ac.setBalance(sc.nextDouble());
		System.out.println("**************************************************************");
		System.out.println("Congratulation.... Account Has Been Created Successfully......");
		System.out.println("**************************************************************");
	}
	// display account details
	public void viewAccountDetails() 
	{
		if(ac != null)
		{
			System.out.println("**************************************************************");
			System.out.println("\t\t\t Account Details ");
			System.out.println("**************************************************************");
			System.out.println("Account Number      : " +ac.getAcno());
			System.out.println("Account Holder Name : " + ac.getName());
			System.out.println("Address             : " + ac.getAddress());
			System.out.println("Adhar Number        : " + ac.getAdharNo());
			System.out.println("Pancard Number      : " + ac.getPanNo());
			System.out.println("Mobile Number       : " + ac.getMobileNo());
			System.out.println("Gender              : " + ac.getGender());
			System.out.println("Opening Balance     : " + ac.getBalance());
			System.out.println("**************************************************************");
		}
		else
		{
			System.out.println("**************************************************************");
			System.out.println("Please First Create Account And Then Show Details");
			System.out.println("**************************************************************");
		}
	}
	//deposit money
	public void depositeMoney()
	{
		if(ac != null)
		{
			double oldBalance = ac.getBalance();
			System.out.println("Enter the amount : ");
			int newBalance = sc.nextInt();
			
			if(newBalance >= 100 && newBalance <=15000)
			{
				double amount = oldBalance + newBalance;
				ac.setBalance(amount);
				System.out.println("**************************************************************");
				System.out.println("Congratulation....Your Amount Deposited Successfully.......");
				System.out.println("**************************************************************");
			}
			else
			{
				System.out.println("**************************************************************");
				System.out.println("Please Enter Amount Between 100 to 15000");
				System.out.println("**************************************************************");
			}	
		}
		else
		{
			System.out.println("**************************************************************");
			System.out.println("Please First Create Account And Then Deposit Money");
			System.out.println("**************************************************************");
		}
	}
	
	public void withdrawMoney()
	{
		if(ac != null)
		{
			double currentBalance = ac.getBalance();
			System.out.println("Enter the amount for withdrowing : ");
			int newBalance = sc.nextInt();
			if(newBalance >= 100 && newBalance <=15000)
			{
				double amount = currentBalance - newBalance ;
				ac.setBalance(amount);
				System.out.println("**************************************************************");
				System.out.println("Congratulation.....Your Amount Withdrown Successfully.......");
				System.out.println("**************************************************************");
			}
			else
			{
				System.out.println("**************************************************************");
				System.out.println("Please Enter Amount Between 100 to 15000");
				System.out.println("**************************************************************");
			}
		}
		else
		{
			System.out.println("**************************************************************");
			System.out.println("Please First Create Account And Then You Can Withdrown Money");
			System.out.println("**************************************************************");
		}
	}
	// show bank account balance
	public void showBalance() 
	{
		if(ac != null)
		{
			System.out.println("**************************************************************");
			System.out.println("Your Current Balance is : " + ac.getBalance());
			System.out.println("**************************************************************");
		}
		else
		{
			System.out.println("**************************************************************");
			System.out.println("Please First Create Account And Then Show Balance....");
			System.out.println("**************************************************************");
		}
	}
	// updating the details
	public void updateDetails()
	{
		if(ac != null)
		{
			System.out.println("**************************************************************");
			System.out.println("\t\tWelcome to Updating Section ");
			System.out.println("**************************************************************");
			boolean flag = true ;
			while (flag)
			{
				System.out.println("**************************************************************");
				System.out.println("Enter 1 : To Update Name");
				System.out.println("Enter 2 : To Update Address");
				System.out.println("Enter 3 : To Update Mobile Number");
				System.out.println("Enter 4 : Exit");
				int ch = sc.nextInt();
				System.out.println("**************************************************************");
				switch (ch) 
				{
				case 1 : String oldName = ac.getName();
					    System.out.println("Enter the new name : ");	
						ac.setName(sc.next()+sc.nextLine());
						System.out.println("**************************************************************");
						System.out.println("Congratulation name updated successfully....");
						System.out.println("Your old name is : " + oldName + " And Your New Name is : " + ac.getName());
						System.out.println("**************************************************************");
					break;
				case 2: String oldAddress = ac.getAddress();
						System.out.println("Enter your New Address :");
						ac.setAddress(sc.next()+sc.nextLine());
						System.out.println("**************************************************************");
						System.out.println("Congratulation address has been updated successfully...");
						System.out.println("Your old Address : "+ oldAddress + " And your New Address is :" + ac.getAddress());
						System.out.println("**************************************************************");
					break;
				case 3: long oldNum = ac.getMobileNo();
					System.out.println("Enter your mobile number : " );
					ac.setMobileNo(sc.nextLong());
					System.out.println("**************************************************************");
					System.out.println("Congratulation mobile has been updated successfully.....");
					System.out.println("Your old mobile number : " + oldNum + " And your New Mobile number : " + ac.getMobileNo());
					System.out.println("**************************************************************");
					break;
				case 4 : 
					flag = false;
					break;
				default :
					System.out.println("**************************************************************");
					System.out.println("Invalid input.........");
					System.out.println("**************************************************************");
					break;
					
				}
			}		
		}
		else 
		{
			System.out.println("**************************************************************");
			System.out.println("Please First Create Account And Then Update Your Details.....");
			System.out.println("**************************************************************");
		}
	}
}
