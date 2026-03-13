package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class ClientDemo
{
 private static SessionFactory factory;

 public static void main(String[] args)
 {

  factory = new Configuration()
   .configure("hibernate.cfg.xml")
   .addAnnotatedClass(Library.class)
   .buildSessionFactory();

  Scanner sc = new Scanner(System.in);

  int choice;

  do
  {
   System.out.println("\n----- Library Menu -----");
   System.out.println("1 Insert");
   System.out.println("2 Delete");
   System.out.println("3 Display");
   System.out.println("4 Exit");

   System.out.print("Enter choice: ");
   choice = sc.nextInt();
   sc.nextLine();

   switch(choice)
   {

    case 1:
     insert(sc);
     break;

    case 2:
     delete(sc);
     break;

    case 3:
     display();
     break;

    case 4:
     System.out.println("Exiting...");
     break;

    default:
     System.out.println("Invalid choice");

   }

  }while(choice!=4);

  factory.close();
 }

 public static void insert(Scanner sc)
 {

  Session session = factory.openSession();
  Transaction tx = session.beginTransaction();

  System.out.print("Enter name: ");
  String name = sc.nextLine();

  System.out.print("Enter description: ");
  String desc = sc.nextLine();

  System.out.print("Enter status: ");
  String status = sc.nextLine();

  System.out.print("Enter author: ");
  String author = sc.nextLine();

  System.out.print("Enter category: ");
  String category = sc.nextLine();

  Library lib = new Library();

  lib.setName(name);
  lib.setDescription(desc);
  lib.setDate(new Date());
  lib.setStatus(status);
  lib.setAuthor(author);
  lib.setCategory(category);

  session.save(lib);

  tx.commit();
  session.close();

  System.out.println("Record Inserted Successfully");

 }

 public static void delete(Scanner sc)
 {

  Session session = factory.openSession();
  Transaction tx = session.beginTransaction();

  System.out.print("Enter ID: ");
  int id = sc.nextInt();

  Library lib = session.get(Library.class,id);

  if(lib!=null)
  {
   session.delete(lib);
   System.out.println("Record Deleted");
  }
  else
  {
   System.out.println("Record Not Found");
  }

  tx.commit();
  session.close();

 }

 public static void display()
 {

  Session session = factory.openSession();

  List<Library> list =
   session.createQuery("from Library",Library.class).list();

  for(Library l : list)
  {
   System.out.println(l);
  }

  session.close();
 }
}