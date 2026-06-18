package PayrolSystem;

public  class Main {

    public static void main(String[] args) {
        PayrollSystem objPayrollSystem = new PayrollSystem();
        Parttime  Parttimeobj = new Parttime("Ogungbe Oluwatosin Samuel", 1,2,9);
        FulltimeEmployee  objFulltimeEmployee = new FulltimeEmployee("Famoroti Olaonipekun Micheal", 2,10 );
        objPayrollSystem.AddEmployees(Parttimeobj);
        objPayrollSystem.AddEmployees(objFulltimeEmployee);
        objPayrollSystem.DisplayEmployer();

        System.out.println("Remove employee!");
        objPayrollSystem.RemoveEmployees(1);
        System.out.println("========The new Employee is :==========");
        objPayrollSystem.DisplayEmployer();















    }
}