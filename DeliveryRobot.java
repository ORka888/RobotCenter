public class DeliveryRobot extends Robot
{
    private int capacity;
    private int packages = 0;
    public DeliveryRobot(String name, int capacity)
    {
        super(name);
        this.capacity = capacity;
    }
    @Override
    public void work(int amount)
    {
        if(!canWork(amount))
            return;
        if(amount > capacity)
        {
            System.out.println(getName() + " capacity exceeded");
            return;
        }
        packages += amount;
        System.out.println(getName() + " delivered " + amount + " package(s)");
    }
    @Override
    public int getCompletedTasks(){return packages;}
    @Override
    public void printStatus()
    {
        System.out.println(getName() + ": " + packages + " packages");
    }
}
