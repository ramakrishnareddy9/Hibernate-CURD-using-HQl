package org.hibernate;

import org.hibernate.DAO.EmployeeDAO;
import org.hibernate.DAO.EmployeeDAOImpl;
import org.hibernate.entity.Employee;

import java.util.List;

public class App {

    public static void main(String[] args) {

        EmployeeDAO dao = new EmployeeDAOImpl();
        // Create
        dao.create(new Employee("Rama", "rama@gmail.com"));
        // Update
        dao.updateName(1, "Rama Krishna");
        // Read
        List<Employee> employees = dao.getAll();
        employees.forEach(e ->
                System.out.println(e.getEmpId() + " " + e.getEmpName() + " " + e.getEmpEmail())
        );
        // Delete
        dao.deleteById(1);
    }
}
