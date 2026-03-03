package com.himani.programs;
import java.util.List;
import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import com.himani.entities.Accounts;
import jakarta.persistence.Query;

public class SearchAccounts {
	public static void main(String[] args) {
		Configuration cfg=new Configuration().configure();
		SessionFactory sf=cfg.addAnnotatedClasses(Accounts.class).buildSessionFactory();
		Session ses=sf.getCurrentSession();
		ses.beginTransaction();
		
		String typ;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the account type to search");
		typ=sc.nextLine();
		
		Query q=ses.createQuery("from Accounts",Accounts.class);
		 List<Accounts> list=q.getResultList();
		 
		 list.stream().filter(a->a.getAcctype().equals(typ)).forEach(a->System.out.println(a.getAccnm()));
			ses.close();
	}

}
