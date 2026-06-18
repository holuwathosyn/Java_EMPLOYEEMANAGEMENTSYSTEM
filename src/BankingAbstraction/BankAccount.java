package  BankingAbstraction;


public  class BankAccount {
private  String NameOfUser;
private  double AccountBalance;
private  int UserAge;
private  String AccountType;
private  String PlaceOfResidence;

public  BankAccount(String NameOfUser, double AccountBalance,
                    int UserAge,   String AccountType,   String PlaceOfResidence){
    this.AccountBalance=AccountBalance;
    this.AccountType=AccountType;
    this.UserAge=UserAge;
    this.NameOfUser=NameOfUser;
    this.PlaceOfResidence =PlaceOfResidence;
}

    public double getAccountBalance() {
        return AccountBalance;
    }

    public int getUserAge() {
        return UserAge;
    }

    public String getAccountType() {
        return AccountType;
    }

    public String getNameOfUser() {
        return NameOfUser;
    }

    public String getPlaceOfResidence() {
        return PlaceOfResidence;
    }

}