package employee_controller;

import employee_model.employee;
import employee_model.employee_dao;
import employee_view.employeeView;

public class employeeController {

	public employee_dao dao;
	public employeeView view;

	public employeeController(employee_dao dao, employeeView view) {
		super();
		this.dao = dao;
		this.view = view;
	}
	
	public void run() {
		while(true) {
			int choice = view.showMenu();
			
			switch (choice) {
			case 1: {
				String name = view.getEmployeeName();
				String gender = view.getEmployeeGender();
				int age = view.getEmployeeAge();
				int salary = view.getEmployeeSalary();
				
				employee st = new employee(name, age,salary,gender);
				int i = dao.insert(st);
				
				if(i != 0) {
					System.out.println("success");
				}else {
					System.out.println("something went wrong");
				}
				break;
			}
			case 2:{
				break;
			}
			default:
				throw new IllegalArgumentException("Unexpected value: " + choice);
			}
		}
		
	}

}
