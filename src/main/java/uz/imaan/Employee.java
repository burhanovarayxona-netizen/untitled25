package uz.imaan;

public class Employee {
    private String name;
    private double salary;

    public Employee ( String name, double salary){
        this.name=name;
        this.salary=salary;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSalary(double salary) {
        if ( salary >= 0) {
            this.salary=salary;
        } else {
            System.out.println("Notogri maosh kiritildi");
        }
    }

     public void increaseSalary(double percent){
         salary=salary * percent / 100;
     }
     public void ShowInfo (){
         System.out.println("ISmi : " + name);
         System.out.println( " Maoshi : " + salary);
     }








}
