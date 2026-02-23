package org.example.dao;

import org.example.connection.ConnectionProvider;
import org.example.entities.Employee;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Dao {
    private Connection connection;

    public Dao(Connection connection) {
        this.connection = connection;
    }

    public Employee addEmp(Employee emp){
        try{
        String id= emp.getEmpId();
        String name= emp.getEmpName();
        String salary= emp.getEmpSalary();
        String city= emp.getEmpCity();
        PreparedStatement preparedStatement= connection.prepareStatement("insert into employee  (id , name , salary, city) values (?,?,?,?)");
        preparedStatement.setString(1,id);
        preparedStatement.setString(2,name);
        preparedStatement.setString(3,salary);
        preparedStatement.setString(4,city);
        int rows=preparedStatement.executeUpdate();
        System.out.println(rows + " row(s) inserted!");

        }catch (Exception e){
            e.printStackTrace();
        }

        return  emp;
    }

    public Employee getEmp(String id){
        Employee emp=new Employee();
        try{

            PreparedStatement preparedStatement=connection.prepareStatement("select * from employee where id=?");
            preparedStatement.setString(1,id);
            ResultSet rs=preparedStatement.executeQuery();

            if (rs.next()){
                emp.setEmpId(id);
                emp.setEmpName(rs.getString("name"));
                emp.setEmpSalary(rs.getString("salary"));
                emp.setEmpCity(rs.getString("city"));
            }else{
                return  null;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return  emp;
    }

    public List<Employee> employeeList(){
        List<Employee> employees=new ArrayList<>();

        try{
            Statement st=connection.createStatement();
            ResultSet rs=st.executeQuery("select * from employee");
            while(rs.next()){
                Employee emp=new Employee(
                        rs.getString("id"),
                        rs.getString("name"),
                        rs.getString("salary"),
                        rs.getString("city")
                );
                employees.add(emp);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return  employees;
    }

    public  void updateEmployee(Employee emp){
        try{
            String id= emp.getEmpId();
            String name= emp.getEmpName();
            String salary= emp.getEmpSalary();
            String city= emp.getEmpCity();
            PreparedStatement preparedStatement=connection.prepareStatement("update  employee set name=?, salary=?, city=? where id=?");
            preparedStatement.setString(1,name);
            preparedStatement.setString(2,salary);
            preparedStatement.setString(3,city);
            preparedStatement.setString(4,id);
        int rows=preparedStatement.executeUpdate();
            System.out.println(rows+" rows updated");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }


    public  void deleteEmployee(String id){
        try{
            PreparedStatement preparedStatement=connection.prepareStatement("delete from employee where id=?");
            preparedStatement.setString(1,id);
            int rows=preparedStatement.executeUpdate();
            System.out.println(rows+" row deleted");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }





}
