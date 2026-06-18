public  class BankInfomation {
    private  double Amount;
    private  double Savings;
    private  String accountNumber;
    private     String bankName;
    private  String transactionType;
    BankInfomation(double Amount, String accountNumber, double Savings,  String bankName,  String transactionType){
      this.Savings = Savings;
       this.Amount=Amount;
        this.accountNumber=accountNumber;
        this.bankName=bankName;
        this.transactionType=transactionType;
    }

public  String GETAccountNumber(){
        return  accountNumber;
}
public double   GetAmount(){
        return  Amount;
}
public  String bankName(){
        return  bankName;
}
public  String transactionType(){
        return  transactionType;
}
public   double GetSavings(){
        return  Savings;
}
public  void Transactions(double savings, double Amount ){
        System.out.println("The  divided of savings and  Amount available is:"+ savings / Amount);

}
public void  Transactions(  int savings, double Amount ){
        System.out.println("The total addition of both is:"+ savings + Amount);
}
}