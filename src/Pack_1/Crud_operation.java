package Pack_1;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class Crud_operation extends Main_crud 
{
	Scanner scn=new Scanner(System.in);
	public void viewData() throws Exception
	{
		String dburl="jdbc:mysql://localhost:3306/jdbcdemo?user=root&password=root";
		Connection con=DriverManager.getConnection(dburl);
		String query="SELECT * FROM CRUD";
		Statement st=con.createStatement();
		ResultSet rs=st.executeQuery(query);
		System.out.println("Table Name CRUD");
		System.out.println("------------------------------");
		while(rs.next()) 
		{
			System.out.println("Emp_Id is "+rs.getInt(1));
			System.out.println("Emp_Name is "+rs.getString(2));
			System.out.println("Emp_Salary is "+rs.getInt(3));
			System.out.println("-----------------------------");
		}
		con.close();
		st.close();
		rs.close();
	}
	public void insertData()throws Exception
	{
		String dburl="jdbc:mysql://localhost:3306/jdbcdemo?user=root&password=root";
		Connection con=DriverManager.getConnection(dburl);
		System.out.print("Enter the Employee_id:");
		int emp_Id=scn.nextInt();
		System.out.print("Enter the Employee_Name:");
		scn.nextLine();
		String emp_Name=scn.nextLine();
		System.out.print("Enter the Employee_Salary:");
		int emp_Salary=scn.nextInt();
		String query="INSERT INTO CRUD VALUES (?,?,?)";
		PreparedStatement pst=con.prepareStatement(query);
		pst.setInt(1,emp_Id);
		pst.setString(2,emp_Name);
		pst.setInt(3, emp_Salary);
		int row=pst.executeUpdate();
		System.out.println(row+" Row Insert Successfully");
		con.close();
		pst.close();
	}
	public void deleteData()throws Exception
	{
		String dburl="jdbc:mysql://localhost:3306/jdbcdemo?user=root&password=root";
		Connection con=DriverManager.getConnection(dburl);
		System.out.print("Enter the Employee_id to Delete:");
		int emp_Id=scn.nextInt();
		String query="DELETE FROM CRUD WHERE EMP_ID=?";
		PreparedStatement pst=con.prepareStatement(query);
		pst.setInt(1,emp_Id);
		int row=pst.executeUpdate();
		System.out.println(row+" Row Deleted Successfully");
		con.close();
		pst.close();
	}
	public void updateData()throws Exception
	{
		String dburl="jdbc:mysql://localhost:3306/jdbcdemo?user=root&password=root";
		Connection con=DriverManager.getConnection(dburl);
		System.out.print("Enter the Employee_Salary:");
		int Salary=scn.nextInt();
		System.out.print("Enter the Employee_id to Update:");
		int emp_Id=scn.nextInt();
		String query="UPDATE CRUD SET SALARY=? WHERE EMP_ID=?";
		PreparedStatement pst=con.prepareStatement(query);
		pst.setInt(1,Salary);
		pst.setInt(2,emp_Id);
		int row=pst.executeUpdate();
		System.out.println(row+" Row Updated Successfully");
		con.close();
		pst.close();
	}
}














