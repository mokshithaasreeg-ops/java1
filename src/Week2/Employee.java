package Week2;

import java.util.Scanner;

public class Employee {
	 int eid;
	 String ename;
	 String qua;
	 int leaves;
	 float salary;
	 
	  void setDetails(){
		 Scanner sc = new Scanner(System.in);
		 System.out.println("enter the id,name,qua,leaves available,salary: ");
		
		 eid = sc.nextInt();
		 sc.nextLine();
         ename = sc.nextLine();
         
         qua = sc.next();
         leaves = sc.nextInt();
         salary = sc.nextFloat();
         
         
	  }
	  void displayDetails()
	  {
		  System.out.println("Id: " + eid);
		  System.out.println("name: " + ename);
		  System.out.println("qualification: " + qua);
		  System.out.println("leaves available: " + leaves);
		  System.out.println("salary: " + salary);
		  		
	  }
	  void calAnnualSalary()
	  {
		  System.out.println("Annual salary : " + (salary*12));
	  }
	  void applyLeaves(int d)
	  {
		  if(d>=leaves) {
			  leaves-=d;
			  System.out.println("Leaves granted");}
		  else
			  System.out.println("leaves not granted");
	  }
		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			Employee e1= new Employee();
			e1.setDetails();
			e1.displayDetails();
			e1.calAnnualSalary();
			System.out.println("enter no of leaves available");
			e1.applyLeaves(sc.nextInt());
			Employee e2 = new Employee();
			e2.setDetails();
			e2.displayDetails();
			e2.calAnnualSalary();
			e2.applyLeaves(sc.nextInt());
			Employee e3 = new Employee();
			e3.setDetails();
			e3.displayDetails();
			e3.calAnnualSalary();
			e3.applyLeaves(sc.nextInt());
			sc.close();
		}

			
			
			

		}




