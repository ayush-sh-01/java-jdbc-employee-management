package employee_view;

import java.util.Scanner;

public class employeeView {

	private Scanner sc = new Scanner(System.in);

	public int showMenu() {

		System.out.println("Enter 1 to insert value in table");
		System.out.println("Enter 2 to exit the process");

		return sc.nextInt();

	}

	public String getEmployeeName() {
		sc.nextLine();
		System.out.println("enter name : ");
		return sc.nextLine();
	}

	public String getEmployeeGender() {
		System.out.println("enter gender : ");
		return sc.nextLine();
	}

	public int getEmployeeSalary() {
		System.out.println("enter salary : ");

		return sc.nextInt();
	}

	public int getEmployeeAge() {
		System.out.println("enter age : ");
		return sc.nextInt();

	}
}
