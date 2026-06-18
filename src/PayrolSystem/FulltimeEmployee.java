package PayrolSystem;

public  class FulltimeEmployee  extends  Employee{
    private  double MonthlySalary;

    public FulltimeEmployee(String Name, int id, double MonthlySalary){
        super(Name, id);
    this.MonthlySalary=MonthlySalary;
    }

    public double getMonthlySalary() {
        return MonthlySalary;
    }

    @Override
    public  double CalculatedSalary() {
        return MonthlySalary;
    }
}