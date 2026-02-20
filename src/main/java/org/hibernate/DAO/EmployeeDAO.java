package org.hibernate.DAO;

import org.hibernate.entity.Employee;
import java.util.List;

public interface EmployeeDAO {
    void create(Employee employee);
    void updateName(int id, String name);
    void deleteById(int id);
    List<Employee> getAll();
}