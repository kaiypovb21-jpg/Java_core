package company;

public class Manager extends Employee {
    private int percent;

    Manager(String name, int percent){
        super(name);
        this.percent = percent;
    }

    @Override
    public int getSalary(){
        return 50000;
    }

    public int getPercent(){
        return percent;
    }
}
