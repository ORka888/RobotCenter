public class ControlStation
{
    private Robot[] robots;
    private int selected = 0;
    private Button powerButton = new Button("Power");
    private Button nextButton = new Button("Next");
    private Dial workDial = new Dial("Work");
    private Button emergencyButton = new Button("Emergency");
    public ControlStation(Robot[] robots)
    {
        this.robots = robots;

        powerButton.setOnPressListener(() -> getSelectedRobot().togglePower());

        nextButton.setOnPressListener(new Button.OnPressListener() {
            @Override
            public void onPress()
            {
                selectNext();
            }
        });

        workDial.setOnDialListener(new Dial.OnDialListener() {
            @Override
            public void onPress()
            {
                getSelectedRobot().work(1);
            }
            @Override
            public void onRotate(int amount)
            {
                getSelectedRobot().work(amount);
            }
        });

        emergencyButton.setOnPressListener(() -> turnOffAll());
    }
    private void selectNext()
    {
        selected++;
        if(selected == robots.length)
            selected = 0;
        System.out.println("Selected: " + getSelectedRobot().getName());
    }
    private void turnOffAll()
    {
        for(int i = 0; i < robots.length; i++)
        {
            if(robots[i].isActive())
                robots[i].togglePower();
        }
    }
    public Robot getSelectedRobot(){return robots[selected];}
    public Dial getWorkDial(){return workDial;}
    public Control[] getControls(){return new Control[]{powerButton, nextButton, workDial, emergencyButton};}
    public void printStatus()
    {
        int sum = 0;
        for(int i = 0; i < robots.length; i++)
        {
            robots[i].printStatus();
            sum += robots[i].getCompletedTasks();
        }
        System.out.println("Total completed: " + sum);
    }
}
