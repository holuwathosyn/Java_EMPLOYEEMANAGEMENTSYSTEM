package PayrolSystem;

public abstract  class Employee {
    private  String Name;
    private  int id;

    public  Employee(String Name, int id){
        this.Name =Name;
        this.id = id;
    }

    public String getName() {
        return Name;
    }

    public int getId() {
        return id;
    }

    public  abstract  double     CalculatedSalary();

    public  String toString(){
return  "User name \n" + Name + "User id \n"+ id  + CalculatedSalary();
    }
}

