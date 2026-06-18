package  BankingAbstraction;


import java.util.ArrayList;

public  class  SavingsAccount {
    public ArrayList<BankAccount> bankAccounts;
    public  SavingsAccount(){
        bankAccounts = new ArrayList<>();
    }
    public void   AddCustomers( BankAccount bankAccount){
        this.bankAccounts.add(bankAccount);
    }
public  void DisplayAccount(BankAccount bankAccount){
        System.out.println("Account name"+ bankAccount.getNameOfUser()+" Account balance:"+ bankAccount.getAccountBalance() +"user age" + bankAccount.getUserAge()
        +"Account type" + bankAccount.getAccountType() + "place of residence" + bankAccount.getPlaceOfResidence());
}
}