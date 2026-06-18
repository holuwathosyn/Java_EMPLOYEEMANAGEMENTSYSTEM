package Polymorphism;

import com.sun.tools.javac.Main;

public  class MainCustomers  extends   ExtendCustomerBank{
    @Override
    public  void  UserName(){
        System.out.println("Name is Ogungbe Oluwatosin Samuel");
    }

    public static void main(String[] args) {
        ExtendCustomerBank objExtendCustomerBank = new ExtendCustomerBank();
        objExtendCustomerBank.UserName();
        MainCustomers objMainCustomers = new MainCustomers();
        objMainCustomers.UserName();
    }



}