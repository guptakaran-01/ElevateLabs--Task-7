package org.example;

import org.example.connection.ConnectionProvider;
import org.example.dao.Dao;
import org.example.entities.Employee;

import java.util.List;
import java.util.Scanner;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {

        Dao dao=new Dao(ConnectionProvider.getConnection());
        Scanner sc =new Scanner(System.in);
        boolean flag=true;
        System.out.println("Welcome to Employee Database management System");
        while(flag){
            System.out.println("Enter 1 to Add Employee details");
            System.out.println("Enter 2 to Display Employee details");
            System.out.println("Enter 3 to Display all Employee details");
            System.out.println("Enter 4 to Update Employee details");
            System.out.println("Enter 5 to Delete Employee details");
            System.out.println("Enter 6 to Exit");

            int choice=sc.nextInt();

            switch (choice){
                case 1:
                    System.out.println("Enter Employee Details id , name , salary and city");
                    Employee emp=new Employee();
                    emp.setEmpId(sc.next());
                    emp.setEmpName(sc.next());
                    emp.setEmpSalary(sc.next());
                    emp.setEmpCity(sc.next());
                    Employee e=dao.addEmp(emp);
                    System.out.println(e);
                    break;
                case 2:
                    System.out.println("Enter the id of the employee");
                     Employee e1=dao.getEmp(sc.next());
                    System.out.println(e1);
                    break;
                case 3:
                    List<Employee> employees=dao.employeeList();
                    for(Employee emp2: employees){
                        System.out.println(emp2);
                    }
                    break;
                case 4:

                    System.out.println("Enter Employee Details id , name , salary and city to Update");
                    Employee emp1=new Employee();
                    emp1.setEmpId(sc.next());
                    emp1.setEmpName(sc.next());
                    emp1.setEmpSalary(sc.next());
                    emp1.setEmpCity(sc.next());
                    dao.updateEmployee(emp1);
                    break;
                case 5:
                    System.out.println("Enter the id of the employee");
                    dao.deleteEmployee(sc.next());

                    break;
                case 6:
                    flag=false;

                    break;
                default:
                    System.out.println("Enter Valid Choice");
                    break;
            }



        }
        System.out.println("Thanks for Your Time ");

    }
}
