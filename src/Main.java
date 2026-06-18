
public  class Main {
    public static void main(String[] args) {
        BankInfomation objBankInfomation = new BankInfomation(200,
                "09347y34734", 9000, "Kuda bank", "debit");
        objBankInfomation.bankName();
        objBankInfomation.Transactions(10000, 3000);
       System.out.println( objBankInfomation.bankName());
        System.out.println(objBankInfomation.GETAccountNumber());
       System.out.println( objBankInfomation.GetAmount());
      System.out.println(  objBankInfomation.GetSavings());
        System.out.println(objBankInfomation.transactionType());

    }
}