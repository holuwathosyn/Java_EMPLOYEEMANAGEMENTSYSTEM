package PayrolSystem;

public  class Parttime extends Employee {
    private  double HourlyPay;
    private  int Horlyworked;


public  Parttime(String Name, int id,double HourlyPay,int Horlyworked){
    super(Name, id);
    this.HourlyPay = HourlyPay;
    this.Horlyworked = Horlyworked;
}

    public double getHourlyPay() {
        return HourlyPay;
    }

    public int getHorlyworked() {
        return Horlyworked;
    }

    @Override
    public double CalculatedSalary() {
        return Horlyworked * HourlyPay;
    }
}