package Abstraction;
public  abstract class Triangle {
    private  String NameofUSER;
    private  String Password;
    private  int Age;
    private  double Balance;

    public  Triangle(String NameofUSER, String Password, int Age,  double Balance){
        this.Age =Age;
        this.NameofUSER = NameofUSER;
        this.Password = Password;
        this.Balance = Balance;
    }
    public  abstract void  Transfer(double Amount);

    public  abstract  void  Withdrawal(double Amount);

    public double getBalance() {
        return Balance;
    }

    public int getAge() {
        return Age;
    }

    public String getNameofUSER() {
        return NameofUSER;
    }

    public String getPassword() {
        return Password;
    }
}