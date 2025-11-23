package Pack_1;
import java.util.Scanner;
public class Main_crud 
{
	public static void main(String[] args) throws Exception
	{
		Crud_operation cp=new Crud_operation();
		Scanner scn=new Scanner(System.in);
		int choice;
		do 
		{
			System.out.println("CRUD_OPERATION");
			System.out.println("1.Read");
			System.out.println("2.Insert");
			System.out.println("3.Delete");
			System.out.println("4.Update");
			System.out.println("5.Exit");
			System.out.print("Enter Your Choice:");
			choice=scn.nextInt();
			switch(choice) 
			{
				case 1:cp.viewData();
						break;
				case 2:cp.insertData();
						break;
				case 3:cp.deleteData();
						break;
				case 4:cp.updateData();
						break;
				case 5:System.out.println("Application Exit");
						break;
				default:System.out.println("Invalid Input");
						break;
			}
		}while(choice!=5);
		System.out.println("-------------------------");
		
			
		
	}
}
