package com.klu.app;

import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import com.klu.model.Department;
import com.klu.model.Employee;
import com.klu.util.HibernateUtil;

public class MainApp {
    static SessionFactory factory = HibernateUtil.getSessionFactory();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n====== EMPLOYEE MENU ======");
            System.out.println("1. INSERT EMPLOYEE");
            System.out.println("2. VIEW EMPLOYEE");
            System.out.println("3. UPDATE EMPLOYEE SALARY");
            System.out.println("4. DELETE EMPLOYEE");
            System.out.println("5. EXIT");
            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    insertEmployee(sc);
                    break;
                case 2:
                    viewEmployee(sc);
                    break;
                case 3:
                    updateEmployeeSalary(sc);
                    break;
                case 4:
                    deleteEmployee(sc);
                    break;
                case 5:
                    System.out.println("Thank You!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 5);

        sc.close();
        factory.close();
    }

    public static void insertEmployee(Scanner sc) {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        System.out.print("Enter Employee Name: ");
        String name = sc.next();
        System.out.print("Enter Employee Salary: ");
        double salary = sc.nextDouble();
        System.out.print("Enter Department ID: ");
        int deptId = sc.nextInt();
        System.out.print("Enter Department Name: ");
        String deptName = sc.next();

        Department dept = new Department();
        dept.setDeptid(deptId);
        dept.setDeptname(deptName);

        Employee emp = new Employee();
        emp.setId(id);
        emp.setName(name);
        emp.setSalary(salary);
        emp.setDepartment(dept);

        session.save(dept);
        session.save(emp);

        tx.commit();
        session.close();
        System.out.println("Employee inserted successfully!");
    }

    public static void viewEmployee(Scanner sc) {
        Session session = factory.openSession();

        System.out.print("Enter Employee ID to view: ");
        int id = sc.nextInt();

        Employee emp = session.get(Employee.class, id);
        if (emp != null) {
            System.out.println("Employee Details:");
            System.out.println("ID: " + emp.getId());
            System.out.println("Name: " + emp.getName());
            System.out.println("Salary: " + emp.getSalary());
            System.out.println("Department: " + emp.getDepartment().getDeptname());
        } else {
            System.out.println("Employee not found!");
        }

        session.close();
    }


    public static void updateEmployeeSalary(Scanner sc) {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        System.out.print("Enter Employee ID to update: ");
        int id = sc.nextInt();
        Employee emp = session.get(Employee.class, id);

        if (emp != null) {
            System.out.print("Enter new Salary: ");
            double newSalary = sc.nextDouble();
            emp.setSalary(newSalary);
            session.update(emp);
            tx.commit();
            System.out.println("Salary updated successfully!");
        } else {
            System.out.println("Employee not found!");
        }

        session.close();
    }


    public static void deleteEmployee(Scanner sc) {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        System.out.print("Enter Employee ID to delete: ");
        int id = sc.nextInt();
        Employee emp = session.get(Employee.class, id);

        if (emp != null) {
            session.delete(emp);
            tx.commit();
            System.out.println("Employee deleted successfully!");
        } else {
            System.out.println("Employee not found!");
        }

        session.close();
    }
}