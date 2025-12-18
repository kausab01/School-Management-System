 import java.util.Scanner;

class Student
{
	
   int roll;
   String name;
   double p1;
   double p2;
   double p3;

	
	
	void delete()
	{
		roll=0;
		name="";
		p1=0;
		p2=0;
		p3=0;			
	}
	void setdata()
	{
		
		Scanner d= new Scanner(System.in);
		
		System.out.println("Enter rollno : ");
		roll=Integer.parseInt(d.nextLine());
		System.out.println("Enter Name : ");
		name=d.nextLine();
		System.out.println("Enter paper 1 : ");
		p1=Double.parseDouble(d.nextLine());
		System.out.println("Enter paper 2 : ");
		p2=Double.parseDouble(d.nextLine());
		System.out.println("Enter paper 3 : ");
		p3=Double.parseDouble(d.nextLine());
	}
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "|"+roll+"|\t |"+name+"|\t |"+p1+"|\t |"+p2+"|\t |"+p3+"|\t |";
	}

}




public class Test 
{

	public static void main(String[] args)
	{
		System.out.println("Welcome Student Management System");
		
		Scanner a= new Scanner(System.in);
		Student s[]= new Student[10];
		int m=0;
	
boolean p=true;
 while(p)
 {
	    System.out.println("1. Add Student\n2. Show Student\n3. Delete Student\n4. Update Student\n5. Search Student\n0. Exit");
		System.out.println("choice :");
		int ch=a.nextInt();
		
	switch(ch)
	  {
	case 1:
		System.out.println("\t|ADD|");
		System.out.println("add number of student = ");
		int no=a.nextInt();
		int i=0;
	    for(i=m;i<m+no;i++)
		{
		s[i]=new Student();	
		System.out.println("Student : "+(i+1));
		s[i].setdata();
		}
	    m+=no;
	    System.out.println("record  save!!");
	    break;
	case 2:
		System.out.println("\t|SHOW|");
		System.out.println("roll|\tname|\tpaper1|\tpaper2|\tpaper3|\t");
		/* for(int x=0;x<=no;x++)
		   {
			// System.out.print("rollno : "+s.roll);
		   }
		
		  /* for(Student x:s)
		   {
			System.out.println(x);
		   }*/
		
		System.out.println("all record show..!");
		break;
	case 3:
		System.out.println("|DELETE|");
		System.out.println("enter student roll");
		int u=a.nextInt();
		int f=0;
		for(i=0;i<m;i++)
		{
			if(u==s[i].roll)
			{
				System.out.println("roll : "+s[i].roll);
				System.out.println("name : "+s[i].name);
				s[i].delete();
				System.out.println("ok record delete ");
			}
			 else
			 {
			       f++;
			 }
			if(f==m)
		     {
		         System.out.println("this student"+u+"is not added");
		     }
		}
		break;
	case 4:
		System.out.println("\t|UPDATE|");
		System.out.println("enter student roll");
		 u=a.nextInt();
	     f=0;
	     for(i=0;i<m;i++)
	       {
	         if(u==s[i].roll)
	         {
	        	 System.out.println("1 name\n2 paper1\n3 paper2\n4 paper3");
	        	 System.out.println("choice :");
	     		 ch=a.nextInt();
	        	 switch(ch)
	        	 {
	        	 case 1:
	        		 System.out.println("roll no "+s[i].roll+" Current name is "+s[i].name);
	                 System.out.println("Enter new name : ");
	                 String nm=a.nextLine();
	                 System.out.println("Do you really want to chnage "+s[i].name+"to "+nm+"?(y/n)");
	                 System.out.println("choice :");
		     		 ch=a.nextInt();
		     		 if(ch==1)
		     		 {
		     		  s[i].name=nm;
		     		  System.out.println("ok name update");	 
		     		 }
	                 break;
	        	 case 2:
	        		 System.out.println("paper 1  Current marks is "+s[i].p1);
	                 System.out.println("Enter new marks : ");
	                 double z=Double.parseDouble(a.nextLine());
	                 System.out.println("Do you really want to chnage "+s[i].p1+"to "+z+"?(y/n)");
	                 System.out.println("choice :");
		     		 ch=a.nextInt();
		     		 if(ch==1)
		     		 {
		     		 s[i].p1=z;
		     		  System.out.println("ok marks update");	 
		     		 }
	        		 break;
	        	 case 3:
	        		 System.out.println("paper 2  Current marks is "+s[i].p2);
	                 System.out.println("Enter new marks : ");
	                 z=Double.parseDouble(a.nextLine());
	                 System.out.println("Do you really want to chnage "+s[i].p2+"to "+z+"?(y/n)");
	                 System.out.println("choice :");
		     		 ch=a.nextInt();
		     		 if(ch==1)
		     		 {
		     		 s[i].p2=z;
		     		  System.out.println("ok marks update");	 
		     		 }
	        		 break;
	        	 case 4:
	        		 System.out.println("paper 3  Current marks is "+s[i].p3);
	                 System.out.println("Enter new marks : ");
	                 z=Double.parseDouble(a.nextLine());
	                 System.out.println("Do you really want to chnage "+s[i].p3+"to "+z+"?(y/n)");
	                 System.out.println("choice :");
		     		 ch=a.nextInt();
		     		 if(ch==1)
		     		 {
		     		 s[i].p3=z;
		     		  System.out.println("ok marks update");	 
		     		 }
	        		 break;
	        	 } 
	         }
	       }
		break;
	case 5:
		break;
	case 0:
		System.out.println("school close");
		p=false;
		break;
		default :
		  System.out.println("somthing went wrong");
		break;
		//switch()
       }
 }
	
}
	
}
