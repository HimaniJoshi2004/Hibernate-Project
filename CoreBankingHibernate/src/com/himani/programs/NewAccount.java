package com.himani.programs;
import com.himani.entities.Accounts;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import java.util.Scanner;

public class NewAccount {
public static void main(String[] args) {
	Accounts obj=new Accounts();
	int accno;
	String accnm,acctype;
    float balance;
    
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter Account Number");
    accno=sc.nextInt();
    System.out.println("Enter account name");
    accnm=sc.nextLine();
    System.out.println("Enter account Type");
    acctype=sc.nextLine();
    System.out.println("Enter Balance");
    balance=sc.nextFloat();
    
    obj.setAccno(accno);
    obj.setAccnm(accnm);
    obj.setAcctype(acctype);
    obj.setBalance(balance);

    Configuration cfg=new Configuration().configure();
    SessionFactory sf=cfg.addAnnotatedClass(Accounts.class).buildSessionFactory();
    Session ses=sf.getCurrentSession();
    ses.beginTransaction();
    
    ses.persist(obj);
    ses.getTransaction().commit();
    System.out.println("New account inserted in the DB");
    ses.close();
}
}
