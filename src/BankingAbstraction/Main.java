package  BankingAbstraction;


public  class  Main {

    public static void main(String[] args) {

        SavingsAccount objSavingsAccount  = new SavingsAccount();

        BankAccount  objBankAccount1 = new BankAccount("Ogungbe Oluwatosin Samuel", 90_000, 25,"Savings","United Kingdom(Uk)");
        BankAccount objBankAccount2 = new BankAccount("Ogungbe Tomiwa Helen", 899900, 34,"Savings", "Nigeria");

        objSavingsAccount.DisplayAccount(objBankAccount1);
        objSavingsAccount.DisplayAccount(objBankAccount2);
    }
}