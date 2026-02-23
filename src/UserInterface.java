import java.util.Scanner;

public class UserInterface {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Student student=null;
		
		System.out.println("Enter Student Id");
		int id = Integer.parseInt(sc.nextLine()) ;
	
		
		
		System.out.println("Enter Student name");
		String name = sc.nextLine();
		
		
		System.out.println("Enter Department name");
		String dept=sc.nextLine();
		
		System.out.println("Enter gender");
		String gender = sc.nextLine();
		
		
		System.out.println("Enter category");
		String categoery = sc.nextLine();
		
		System.out.println("Enter College fee");
		double collegeFee = Double.parseDouble(sc.nextLine());
		
		if(categoery.equalsIgnoreCase("Hosteller"))
		{
			System.out.println("Enter the room number");
			int roomNumber =Integer.parseInt(sc.nextLine());
			
			System.out.println("Enter the Block name");
			char blockName=sc.nextLine().charAt(0);
			
			System.out.println("Enter the room type");
			String roomType=sc.nextLine();
			
			student=new Hosteller(id, name, dept, gender, categoery, collegeFee, roomNumber, blockName, roomType);
			
		}
		
		else if(categoery.equalsIgnoreCase("DayScholar"))
		{
			System.out.println("Enter Bus number");
			int busNumber =Integer.parseInt(sc.nextLine());
			
			System.out.println("Enter the distance");
			float distance =Float.parseFloat(sc.nextLine());
			
			
		
			
			student=new DayScholar(id, name,  dept, gender, categoery,collegeFee, busNumber, distance);
			
		}
		if(student!=null)
		
		System.out.println("Total College Fee is "+student.calculateTotalFee());
		sc.close();
		
		
		
	}
}
