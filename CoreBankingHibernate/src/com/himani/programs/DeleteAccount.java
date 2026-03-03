package com.himani.programs;
import org.hibernate.Session;
import com.himani.utilities.HibernateUtility;
import jakarta.persistence.Query;
import java.util.Scanner;

public class DeleteAccount {
public static void main(String[] args) {
	int accno;
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the account number to Delete the Accounts");
	accno=sc.nextInt();
	HibernateUtility utility = new HibernateUtility();
	Session ses=utility.getSession();
	
	Query q=ses.createQuery("delete Account where accno=:no");
	q.setParameter("no", accno);
	int cnt=q.executeUpdate();
	if(cnt==1)
		System.out.println("Account deleted");
	else
		System.out.println("account not found");
	ses.close();
}
}
