package org.hibernate.DAO;

import org.hibernate.HibernateUtility.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.entity.Employee;

import java.util.List;

public class EmployeeDAOImpl implements EmployeeDAO {

    @Override
    public void create(Employee employee) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.persist(employee);

        tx.commit();
        session.close();
    }

    @Override
    public void updateName(int id, String name) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.createQuery("update Employee e set e.empName = :name where e.empId = :id")
                .setParameter("name", name)
                .setParameter("id", id)
                .executeUpdate();

        tx.commit();
        session.close();
    }

    @Override
    public void deleteById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.createQuery("delete from Employee e where e.empId = :id")
                .setParameter("id", id)
                .executeUpdate();
        tx.commit();
        session.close();
    }

    @Override
    public List<Employee> getAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Employee> list = session.createQuery("from Employee", Employee.class).list();

        session.close();
        return list;
    }
}
