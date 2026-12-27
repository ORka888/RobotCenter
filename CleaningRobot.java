public class CleaningRobot extends Robot
{
    private int energyPerArea;
    private int battery = 100;
    private int areas = 0;
    public CleaningRobot(String name, int energyPerArea)
    {
        super(name);
        this.energyPerArea = energyPerArea;
    }
    @Override
    public void work(int amount)
    {
        if(!canWork(amount))
            return;
        int energy = amount * energyPerArea;
        if(energy > battery)
        {
            System.out.println(getName() + " not enough battery");
            return;
        }
        battery -= energy;
        areas += amount;
        System.out.println(getName() + " cleaned " + amount + " area(s)");
    }
    @Override
    public int getCompletedTasks(){return areas;}
    @Override
    public void printStatus()
    {
        System.out.println(getName() + ": " + areas + " areas, battery: " + battery);
    }
}
