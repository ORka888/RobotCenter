public class Main
{
    public static void main(String[] args)
    {
        Robot[] robots = {
            new DeliveryRobot("Carrier", 3),
            new CleaningRobot("Cleaner", 10),
            new DeliveryRobot("Mini", 2)
        };

        ControlStation station = new ControlStation(robots);
        Control[] controls = station.getControls();
        Dial dial = station.getWorkDial();

        controls[2].press();
        controls[0].press();
        controls[2].press();
        dial.rotate(3);
        dial.rotate(4);

        controls[1].press();
        dial.rotate(2);
        controls[0].press();
        dial.rotate(6);
        dial.rotate(5);
        dial.rotate(0);

        controls[1].press();
        controls[0].press();
        dial.rotate(2);

        controls[1].press();
        controls[2].press();

        station.printStatus();

        System.out.println();
        System.out.println("More checks:");
        Button b = new Button("Test");
        b.press();
        b.setOnPressListener(() -> System.out.println("first"));
        b.press();
        b.setOnPressListener(() -> System.out.println("second"));
        b.press();

        dial.rotate(-2);
        controls[1].press();
        dial.rotate(4);
        controls[0].press();
        controls[1].press();
        controls[3].press();
        System.out.println("Still selected: " + station.getSelectedRobot().getName());
        station.printStatus();
    }
}
