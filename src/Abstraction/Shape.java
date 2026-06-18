package Abstraction;

public  class Shape  extends  Triangle{
    Shape(String NameofUSER, String Password, int Age,double Balance){
        super(NameofUSER, Password,Age, Balance);
    }

    @Override
    public void Transfer(double Amount) {
        Amount += getBalance();
        System.out.println("You have transferred :"+ Amount +"Successfully." +"Keep banking with us!!!🎉🎉🎉");

    }

    @Override
    public void Withdrawal(double Amount) {
        Amount-=getBalance();

        if (Amount > getBalance()){
            System.out.println("Insufficient funds. Keep banking with us!!!");
        }
        else {
            System.out.println("Transfer of" + Amount +" Successful. keep banking with us!");
        }
    }
}