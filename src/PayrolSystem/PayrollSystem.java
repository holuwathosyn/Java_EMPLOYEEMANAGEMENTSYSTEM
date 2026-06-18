package PayrolSystem;

import java.util.ArrayList;
public  class PayrollSystem {

    private ArrayList<Employee> employeeArrayList;

    public  PayrollSystem(){
        employeeArrayList = new ArrayList<>();
    }


    public  void  AddEmployees(Employee employee){
        employeeArrayList.add(employee);
    }




    public  void  RemoveEmployees( int id){
        Employee RemoveEmployee = null;

        for (Employee employee : employeeArrayList){
            if (employee.getId()==id){
                RemoveEmployee = employee;
                break;
            }
            else {
                System.out.println("An error occured while trying to remove user!");
            }
        }
        if ( RemoveEmployee != null){
            employeeArrayList.remove(RemoveEmployee);
        }
    }
    public  void  DisplayEmployer(){
        for (Employee employee : employeeArrayList){
            System.out.println(employee);
        }
    }

}