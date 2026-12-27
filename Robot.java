public abstract class Robot
{
    private String name;
    private boolean active = false;
    public Robot(String name)
    {
        this.name = name;
    }
    public String getName(){return name;}
    public boolean isActive(){return active;}
    public void togglePower()
    {
        active = !active;
        if(active)
            System.out.println(name + " ON");
        else
            System.out.println(name + " OFF");
    }
    protected boolean canWork(int amount)
    {
        if(amount <= 0)
        {
            System.out.println("Invalid amount");
            return false;
        }
        if(!active)
        {
            System.out.println(name + " is OFF");
            return false;
        }
        return true;
    }
    public abstract void work(int amount);
    public abstract int getCompletedTasks();
    public abstract void printStatus();
}
