package com.klef.crud;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ClientController 
{
public static void main(String args[]) 
{
	ClientController controller = new ClientController(); 
    //controller.addStudent();
	//controller.displayStudent();
	//controller.deleteStudent();
	  controller.updateStudent();
}
public void addStudent() 
{
	Configuration cfg =new Configuration();
	cfg.configure("hibernate.cfg.xml");
	SessionFactory sf = cfg.buildSessionFactory();
	
	Session session =sf.openSession();
	
	Student student = new Student();
	student.setId(1002);
	student.setName("KLEF");
	student.setGender("FEMALE");
	student.setDepartment("ECE");
	student.setCgpa(9.02);
	student.setBacklogs(0);
	student.setEmail("klef@gmail.com");
	student.setContact("8090909090");
	student.setLocation("HYD");
	
	Transaction t = session.beginTransaction();
	
	session.persist(student); //inserting object
	
	t.commit();
	
	System.out.println("Student Inserted Successfully");
	
	session.close();
	sf.close();
  }
public void displayStudent()
{
	Configuration cfg =new Configuration();
	cfg.configure("hibernate.cfg.xml");
	
	SessionFactory sf = cfg.buildSessionFactory();
	
	Session session =sf.openSession();
	
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter student id:");
	int id =sc.nextInt();
	
	Student s = session.find(Student.class,id);
	if(s!=null)
	{
		//System.out.println("Student Id Found");
		//System.out.println(s.toString());
          System.out.println("ID="+s.getId());
          System.out.println("Name="+s.getName());
          System.out.println("Contact="+s.getContact());
          System.out.println("Cgpa="+s.getCgpa());
          System.out.println("Email="+s.getEmail());
          System.out.println("Department="+s.getDepartment());
          System.out.println("Gender="+s.getGender());
          System.out.println("Location="+s.getLocation());
          System.out.println("Backlogs="+s.getBacklogs());
          
	}
	else
	{
	System.out.println("Student Id Notfound");
	}
	
	//no need to use Transaction for select operation
	
	session.close();
	sc.close();
	sf.close();
  }

public void deleteStudent()
{
	Configuration cfg =new Configuration();
	cfg.configure("hibernate.cfg.xml");
	
	SessionFactory sf = cfg.buildSessionFactory();
	
	Session session =sf.openSession();
	
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter student id to delete:");
	int id =sc.nextInt();
	
	Student s = session.find(Student.class,id);
	
	Transaction t = session.beginTransaction();
	
	if(s!=null)
	{
		session.remove(s);  // s is student object
		t.commit();
		System.out.println("Student Record Deleted Successfully");
	}
	else 
	{
		System.out.println("Student Id Not Found To Delete");
	}
	sc.close();
	session.close();
	sf.close();
  }

public void updateStudent()
{
	Configuration cfg =new Configuration();
	cfg.configure("hibernate.cfg.xml");
	
	SessionFactory sf = cfg.buildSessionFactory();
	
	Session session =sf.openSession();
	
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter student id:");
	int id =sc.nextInt();
	
	Student s = session.find(Student.class,id);
	
	Transaction t = session.beginTransaction();
	
	if(s!=null)
	{
		System.out.println("Enter Student Name");
		String name =sc.next();
		System.out.println("Enter Student cgpa");
		double cgpa=sc.nextDouble();
		System.out.println("Enter Student Contact");
		String contact = sc.next();
		s.setName(name);
		s.setCgpa(cgpa);
		s.setContact(contact);
		t.commit();
		System.out.println("Student Record Updated Successfully");
	}
	else
	{
		System.out.println("Student ID Not found to update");
	}
	
	sc.close();
	session.close();
	sf.close();
}
}
