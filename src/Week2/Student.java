package Week2;
import java.util.*;
public class Student {
 int id;
 String name;
 String dept;
 int year;
 float cgpa;
 static String uniName = "Amrita University";
  void setDetails(int i,String n,String d,int y,float c){
	  id = i;
	  name = n;
      dept = d;
      year = y;
      cgpa = c;
  
  }
  void displayDetails()
  {
	  System.out.println(id);
	  System.out.println(name);
	  System.out.println(year);
	  System.out.println(cgpa);
	  System.out.println(dept);
	  		
  }
  void calculateGrade()
  {
	  if(cgpa>9.0 && cgpa<=10.0)
		  System.out.println("Grade O");
	  else if (cgpa>8.0 && cgpa<9.0)
		  System.out.println("Grade A+");
	  else if (cgpa>7.0 && cgpa<6.0)
		  System.out.println("Grade A");
	  else
		  System.out.println("Grade B");
  }
  void examEligibility(float att)
  {
	  if(att>75.0)
		  System.out.println("eligible");
	  else
		  System.out.println("not eligible");
  }
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Student s1 = new Student();
		System.out.println("Enter id,name,dept,year,cgpa: ");
		s1.setDetails(sc.nextInt(),sc.next(),sc.next(),sc.nextInt(),sc.nextFloat());
		s1.displayDetails();
		s1.calculateGrade();
		System.out.println("enter attendance: ");
		s1.examEligibility(sc.nextFloat());
		sc.close();
	}

		
		
		

	}


