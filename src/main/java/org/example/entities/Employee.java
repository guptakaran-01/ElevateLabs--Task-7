package org.example.entities;

public class Employee {
    private String empId;
    private String empName;
    private String empSalary;
    private String empCity;

    public Employee() {
    }

    public Employee(String empId, String empName, String empSalary, String empCity) {
        this.empId = empId;
        this.empName = empName;
        this.empSalary = empSalary;
        this.empCity = empCity;
    }

    public String getEmpId() {
        return empId;
    }

    public void setEmpId(String empId) {
        this.empId = empId;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public String getEmpSalary() {
        return empSalary;
    }

    public void setEmpSalary(String empSalary) {
        this.empSalary = empSalary;
    }

    public String getEmpCity() {
        return empCity;
    }

    public void setEmpCity(String empCity) {
        this.empCity = empCity;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "empId=" + empId +
                ", empName='" + empName + '\'' +
                ", empSalary='" + empSalary + '\'' +
                ", empCity='" + empCity + '\'' +
                '}';
    }
}
