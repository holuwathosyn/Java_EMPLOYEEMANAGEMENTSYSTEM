package Abstraction;

public  class Main {
    public static void main(String[] args) {
Shape shape = new Shape("Ogungbe Oluwatosin Samuel", "Ogungbe2001$",25, 90_000);
shape.Withdrawal(200);
System.out.println(shape.getNameofUSER());
        System.out.println(shape.getAge());
        System.out.println(shape.getBalance());
        System.out.println(shape.getPassword());
    }
}