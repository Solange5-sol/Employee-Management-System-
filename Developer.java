public class Developer extends Employee{
    public Developer(String name, double salary){
        super(name,salary);
    }
    @Override
    public void giveRaise() {
        salary += 1000;
    }

}
