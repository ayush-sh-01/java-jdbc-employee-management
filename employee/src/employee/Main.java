package employee;

import employee_controller.employeeController;
import employee_model.employee_dao;
import employee_view.employeeView;

public class Main {

	public static void main(String[] args) {
		employee_dao dao = new employee_dao();
		employeeView view = new employeeView();
		employeeController contoller = new employeeController(dao, view);
		
		contoller.run();
		
	}

}
