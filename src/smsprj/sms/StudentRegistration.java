package smsprj.sms;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class StudentRegistration {
	static HashMap<Integer, Student> sms=new HashMap<Integer, Student>();
	static Scanner sc=new Scanner(System.in);
	void addStudent() 
	{
		System.out.println("Enter Student Details");
		System.out.println("Enter Student Id");
		int id=sc.nextInt();
		System.out.println("Enter Student Name");
		String name=sc.next();
		System.out.println("Enter student Sem");
		int sem=sc.nextInt();
		System.out.println("enter student email");
		String email=sc.next();
		System.out.println("enter student contact");
		Long contact=sc.nextLong();
		System.out.println("enter departmanet details");
		System.out.println("enter department Id");
		int deId=sc.nextInt();
		System.out.println("enter department name");
		String deptName=sc.next();
		Dept dpt=new Dept(id, deptName);
		Student std=new Student(id, name, deptName, id, email, deId, dpt);
		if(!sms.containsKey(id))
		sms.put(id, std);
		else
			System.out.println("Student Already Registerd");
	}
	void removestudent(int stdId)
	{
		
		if(sms.containsKey(stdId))
		{
			sms.remove(stdId);
		}
		else
			System.out.println("no student By that id");
	}
	Student searchStd(int stdId)
	{
		return sms.get(stdId);
	}
	void printStd()
	{
		System.out.println(sms);
	}
	
	
	public static void main(String[] args) 
	{
		StudentRegistration s=new StudentRegistration();
		Scanner sc=new Scanner(System.in);
		while(true)
		{
			System.out.println("\n1 Add Student");
			System.out.println("2 Remove Student By Id");
			System.out.println("3 Search Student By Id");
			System.out.println("4 Print Student");
			System.out.println("5 Search by Department");
			System.out.println("6 Exit");
			System.out.println("Enter your Choice");
			int ch=sc.nextInt();
			sc.nextLine();
			switch(ch)
			{
			case 1:
			{
				s.addStudent();
				break;
			}
			case 2:
			{
				System.out.println("enter the student Id");
				int id=sc.nextInt();
				s.removestudent(id);
				break;
			}
			case 3:
			{
				System.out.println("enter the student Id to be search");
				int id=sc.nextInt();
				Student std=s.searchStd(id);
				if(std!=null)
				{
					System.out.println(s);
				}
				else 
					System.out.println("no student found");
				break;
			}
			case 4:
			{
				s.printStd();
				break;
			}
			
				
			case 6:
			{
				System.out.println("do you want to Exit yes?");
				System.exit(0);
				break;
			}
			
		}
	}
	}
}
		
	
		

	


