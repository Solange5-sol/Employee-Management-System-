public class Manager extends Employee {
    public Manager(String name, double salary){
        super(name,salary);
    }
    @Override
    public void giveRaise(){
        salary +=salary*0.10;
    }

}
