package company;

public class Hello {
    public static void main(String[] args) {
        Manager beka = new Manager("Beka", 2234);
        System.out.println(beka.getName());
        System.out.println(beka.getSalary());
        System.out.println(beka.getPercent());


        Employee e = new Employee("Test");
        System.out.println(e.getName());
        System.out.println(e.getSalary());


    }

}
